package com.tezza.gatewayservice.saga.gatewayservice.service;

import com.tezza.gatewayservice.saga.gatewayservice.dao.MakerCheckerApprovalDao;
import com.tezza.gatewayservice.saga.gatewayservice.dao.MakerCheckerConfigDao;
import com.tezza.gatewayservice.saga.gatewayservice.dao.MakerCheckerRequestDao;
import com.tezza.gatewayservice.saga.gatewayservice.dto.MakerCheckerApprovalDTO;
import com.tezza.gatewayservice.saga.gatewayservice.mapper.MakerCheckerApprovalMapper;
import com.tezza.gatewayservice.saga.gatewayservice.mapper.MakerCheckerRequestMapper;
import com.tezza.gatewayservice.saga.gatewayservice.model.MakerCheckerApproval;
import com.tezza.gatewayservice.saga.gatewayservice.model.MakerCheckerConfig;
import com.tezza.gatewayservice.saga.gatewayservice.model.MakerCheckerRequest;
import com.tezza.gatewayservice.saga.loanservice.dto.LoanApplicationDTO;
import com.tezza.gatewayservice.security.JwtUtil;
import com.tezza.gatewayservice.security.makerchecker.MakerCheckerActions;
import com.tezza.gatewayservice.security.makerchecker.OperationKeys;
import com.tezza.gatewayservice.security.moduleSecurity.ApplicationModules;
import com.tezza.gatewayservice.security.moduleSecurity.UserModuleAccessService;
import com.tezza.gatewayservice.shared.constants.Constants;
import com.tezza.gatewayservice.shared.exceptions.BadRequestException;
import com.tezza.gatewayservice.shared.exceptions.ForbiddenRequestException;
import com.tezza.gatewayservice.shared.generic.GenericResponse;
import com.tezza.gatewayservice.shared.pagination.PaginatorUtil;
import com.tezza.gatewayservice.shared.service.CustomerNotificationPublisher;
import com.tezza.gatewayservice.shared.service.TelegramAlertService;
import com.tezza.gatewayservice.shared.utils.SecurityUtils;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.PageImpl;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class MakerCheckerWorkflowService {
    private static final Logger log = LoggerFactory.getLogger(MakerCheckerWorkflowService.class);

    private final MakerCheckerConfigDao makerCheckerConfigDao;
    private final MakerCheckerRequestDao makerCheckerRequestDao;
    private final MakerCheckerApprovalDao makerCheckerApprovalDao;
    private final MakerCheckerRequestMapper makerCheckerRequestMapper;
    private final MakerCheckerApprovalMapper makerCheckerApprovalMapper;
    private final MakerCheckerRequestForwardingService makerCheckerRequestForwardingService;
    private final UserModuleAccessService userModuleAccessService;
    private final JwtUtil jwtUtil;
    private final TelegramAlertService telegramAlertService;
    private final CustomerNotificationPublisher customerNotificationPublisher;
    private final ObjectMapper objectMapper;

    public MakerCheckerWorkflowService(MakerCheckerConfigDao makerCheckerConfigDao,
                                       MakerCheckerRequestDao makerCheckerRequestDao,
                                       MakerCheckerApprovalDao makerCheckerApprovalDao,
                                       MakerCheckerRequestMapper makerCheckerRequestMapper,
                                       MakerCheckerApprovalMapper makerCheckerApprovalMapper,
                                       MakerCheckerRequestForwardingService makerCheckerRequestForwardingService,
                                       UserModuleAccessService userModuleAccessService,
                                       JwtUtil jwtUtil,
                                       TelegramAlertService telegramAlertService,
                                       CustomerNotificationPublisher customerNotificationPublisher,
                                       ObjectMapper objectMapper) {
        this.makerCheckerConfigDao = makerCheckerConfigDao;
        this.makerCheckerRequestDao = makerCheckerRequestDao;
        this.makerCheckerApprovalDao = makerCheckerApprovalDao;
        this.makerCheckerRequestMapper = makerCheckerRequestMapper;
        this.makerCheckerApprovalMapper = makerCheckerApprovalMapper;
        this.makerCheckerRequestForwardingService = makerCheckerRequestForwardingService;
        this.userModuleAccessService = userModuleAccessService;
        this.jwtUtil = jwtUtil;
        this.telegramAlertService = telegramAlertService;
        this.customerNotificationPublisher = customerNotificationPublisher;
        this.objectMapper = objectMapper;
    }

    public MakerCheckerRequest createOrGetPendingRequest(String operationKey,
                                                         String apiRoute,
                                                         String targetService,
                                                         String httpMethod,
                                                         String requestBody,
                                                         String requestHash) {
        MakerCheckerConfig config = getActiveConfig(operationKey);
        if (config == null) {
            return null;
        }

        MakerCheckerRequest existingRequest = makerCheckerRequestDao.findByRequestHashAndStatus(requestHash, Constants.PENDING)
                .orElse(null);
        if (existingRequest != null) {
            return existingRequest;
        }

        validateMultiplePendingRequestsPerCreator(config, operationKey, targetService);
        return createPendingRequest(config, operationKey, apiRoute, targetService, httpMethod, requestBody, requestHash);
    }

    public GenericResponse approveRequest(Long requestId, String remarks) {
        MakerCheckerRequest request = getWorkflowRequest(requestId);
        String token = SecurityUtils.getCurrentUserJWT()
                .orElseThrow(() -> new ForbiddenRequestException("Unauthorized. Token not found."));
        String username = SecurityUtils.getCurrentUserLogin()
                .orElseThrow(() -> new ForbiddenRequestException("Unauthorized. Username not found"));

        if (username.equalsIgnoreCase(request.getCreatedBy())) {
            throw new ForbiddenRequestException("Maker cannot approve their own request");
        }

        validateApprovalPermission(request.getOperationKey(), token);

        Integer totalSteps = normalizeTotalLevels(request.getTotalSteps());
        Integer currentLevel = request.getLevelOrder();
        if (currentLevel == null) {
            throw new BadRequestException("Current approval level is missing");
        }

        if (makerCheckerApprovalDao.existsByMakerCheckerRequest_IdAndLevelAndApproverUsername(requestId, currentLevel, username)) {
            throw new BadRequestException("User has already acted on this approval level");
        }

        MakerCheckerConfig config = getRequiredActiveConfig(request.getOperationKey());
        validateSameUserApproval(config, requestId, username);

        MakerCheckerApproval approval = new MakerCheckerApproval();
        approval.setMakerCheckerRequest(request);
        approval.setLevel(currentLevel);
        approval.setApproverUsername(username);
        approval.setApproverName(resolveFullName());
        approval.setStatus(Constants.APPROVED);
        approval.setRemarks(remarks);
        makerCheckerApprovalDao.save(approval);

        Integer nextLevel = getNextLevel(totalSteps, currentLevel);
        if (nextLevel == null) {
            request.setStatus(Constants.APPROVED);
            makerCheckerRequestDao.save(request);
            try {
                executeApprovedRequest(request);
                request.setStatus(Constants.EXECUTED);
            } catch (Exception e) {
                log.error("Failed to execute approved maker checker request {}", request.getId(), e);
                request.setStatus(Constants.FAILED);
                MakerCheckerRequest failed = makerCheckerRequestDao.save(request);
                notifyLoanApplication(failed, Constants.LOAN_APPLICATION_FAILED_MESSAGE);
                return GenericResponse.error(HttpStatus.BAD_REQUEST,
                        "Maker checker request approved but forwarding failed: " + e.getMessage(),
                        makerCheckerRequestMapper.toDto(failed));
            }
        } else {
            request.setLevelOrder(nextLevel);
            request.setStatus(Constants.IN_PROGRESS);
        }

        MakerCheckerRequest updated = makerCheckerRequestDao.save(request);
        if (nextLevel == null) {
            notifyLoanApplication(updated, Constants.LOAN_APPLICATION_APPROVED_MESSAGE);
        }
        telegramAlertService.publishMakerCheckerApproved(updated, approval.getApproverName(), remarks);
        return GenericResponse.success("Maker checker request approved successfully.",
                makerCheckerRequestMapper.toDto(updated));
    }

    public GenericResponse rejectRequest(Long requestId, String remarks) {
        MakerCheckerRequest request = getWorkflowRequest(requestId);
        String token = SecurityUtils.getCurrentUserJWT()
                .orElseThrow(() -> new ForbiddenRequestException("Unauthorized. Token not found."));
        String username = SecurityUtils.getCurrentUserLogin()
                .orElseThrow(() -> new ForbiddenRequestException("Unauthorized. Username not found"));

        if (username.equalsIgnoreCase(request.getCreatedBy())) {
            throw new ForbiddenRequestException("Maker cannot reject their own request");
        }

        validateApprovalPermission(request.getOperationKey(), token);

        normalizeTotalLevels(request.getTotalSteps());
        Integer currentLevel = request.getLevelOrder();
        if (currentLevel == null) {
            throw new BadRequestException("Current approval level is missing");
        }

        MakerCheckerConfig config = getRequiredActiveConfig(request.getOperationKey());
        validateSameUserApproval(config, requestId, username);

        MakerCheckerApproval approval = new MakerCheckerApproval();
        approval.setMakerCheckerRequest(request);
        approval.setLevel(currentLevel);
        approval.setApproverUsername(username);
        approval.setApproverName(resolveFullName());
        approval.setStatus(Constants.REJECTED);
        approval.setRemarks(remarks);
        makerCheckerApprovalDao.save(approval);

        request.setStatus(Constants.REJECTED);
        MakerCheckerRequest updated = makerCheckerRequestDao.save(request);
        notifyLoanApplication(updated, Constants.LOAN_APPLICATION_REJECTED_MESSAGE);
        telegramAlertService.publishMakerCheckerRejected(updated, approval.getApproverName(), remarks);
        return GenericResponse.success("Maker checker request rejected successfully.",
                makerCheckerRequestMapper.toDto(updated));
    }

    @Transactional(readOnly = true)
    public GenericResponse getApprovals(Long requestId) {
        if (!makerCheckerRequestDao.existsById(requestId)) {
            return GenericResponse.error(HttpStatus.NOT_FOUND, "Maker checker request not found", null);
        }

        List<MakerCheckerApprovalDTO> approvals = makerCheckerApprovalDao
                .findAllByMakerCheckerRequest_IdOrderByLevelAscIdAsc(requestId)
                .stream()
                .map(makerCheckerApprovalMapper::toDto)
                .toList();

        return GenericResponse.success("Maker checker approvals retrieved successfully.",
                PaginatorUtil.toPagedResponse(new PageImpl<>(approvals)));
    }

    private MakerCheckerRequest createPendingRequest(MakerCheckerConfig config,
                                                     String operationKey,
                                                     String apiRoute,
                                                     String targetService,
                                                     String httpMethod,
                                                     String requestBody,
                                                     String requestHash) {
        MakerCheckerRequest request = new MakerCheckerRequest();
        request.setOperationKey(operationKey);
        request.setApiRoute(apiRoute);
        request.setTargetService(targetService);
        request.setHttpMethod(httpMethod);
        request.setTotalSteps(normalizeTotalLevels(config.getTotalLevels()));
        request.setLevelOrder(getInitialLevel(config));
        request.setRequestHash(requestHash);
        request.setStatus(Constants.PENDING);
        request.setRequestBody(requestBody);
        request.setCreatedBy(SecurityUtils.getCurrentUserLogin().orElse(null));
        request.setRequesterName(resolveFullName());

        MakerCheckerRequest saved = makerCheckerRequestDao.save(request);
        telegramAlertService.publishMakerCheckerCreated(saved);
        return saved;
    }

    private String resolveFullName() {
        return SecurityUtils.getCurrentUserJWT()
                .map(token -> jwtUtil.extractClaim(token, claims -> claims.get("fullNames", String.class)))
                .filter(name -> name != null && !name.isBlank())
                .orElseGet(() -> SecurityUtils.getCurrentUserLogin().orElse(null));
    }

    private MakerCheckerRequest getWorkflowRequest(Long requestId) {
        MakerCheckerRequest request = makerCheckerRequestDao.findById(requestId)
                .orElseThrow(() -> new BadRequestException("Maker checker request not found"));

        if (isTerminalStatus(request.getStatus())) {
            throw new BadRequestException("Maker checker request is already in terminal status");
        }

        return request;
    }

    private MakerCheckerConfig getActiveConfig(String operationKey) {
        return makerCheckerConfigDao.findFirstByOperationKeyAndStatus(operationKey, Constants.ACTIVE)
                .orElse(null);
    }

    private MakerCheckerConfig getRequiredActiveConfig(String operationKey) {
        return makerCheckerConfigDao.findFirstByOperationKeyAndStatus(operationKey, Constants.ACTIVE)
                .orElseThrow(() -> new BadRequestException("No active maker checker config found for operation"));
    }

    private Integer getInitialLevel(MakerCheckerConfig config) {
        Integer totalLevels = normalizeTotalLevels(config.getTotalLevels());
        return totalLevels > 0 ? 1 : null;
    }

    private Integer getNextLevel(Integer totalSteps, Integer currentLevel) {
        int totalLevels = normalizeTotalLevels(totalSteps);
        if (currentLevel >= totalLevels) {
            return null;
        }
        return currentLevel + 1;
    }

    private int normalizeTotalLevels(Integer totalLevels) {
        if (totalLevels == null || totalLevels < 1) {
            throw new BadRequestException("Maker checker total levels must be at least 1");
        }
        return totalLevels;
    }

    private void validateSameUserApproval(MakerCheckerConfig config, Long requestId, String username) {
        if (Boolean.TRUE.equals(config.getAllowSameUser())) {
            return;
        }

        if (makerCheckerApprovalDao.existsByMakerCheckerRequest_IdAndApproverUsername(requestId, username)) {
            throw new BadRequestException("User cannot approve multiple levels for this request");
        }
    }

    private void validateMultiplePendingRequestsPerCreator(MakerCheckerConfig config,
                                                           String operationKey,
                                                           String targetService) {
        if (Boolean.TRUE.equals(config.getAllowMultiplePendingRequestsPerCreator())) {
            return;
        }

        String createdBy = SecurityUtils.getCurrentUserLogin().orElse(null);
        if (createdBy == null || "anonymousUser".equalsIgnoreCase(createdBy)) {
            return;
        }

        boolean hasOpenRequest = makerCheckerRequestDao.existsByOperationKeyAndTargetServiceAndCreatedByAndStatusIn(
                operationKey,
                targetService,
                createdBy,
                List.of(Constants.PENDING, Constants.IN_PROGRESS)
        );

        if (hasOpenRequest) {
            throw new BadRequestException("You already have an open maker checker request for this operation.");
        }
    }

    private boolean isTerminalStatus(String status) {
        return Constants.APPROVED.equalsIgnoreCase(status)
                || Constants.REJECTED.equalsIgnoreCase(status)
                || Constants.CANCELLED.equalsIgnoreCase(status)
                || Constants.FAILED.equalsIgnoreCase(status)
                || Constants.EXECUTED.equalsIgnoreCase(status);
    }

    private void validateApprovalPermission(String operationKey, String token) {
        String requiredAction = MakerCheckerActions.approveAction(operationKey);
        boolean hasPermission = userModuleAccessService.hasPermission(
                ApplicationModules.MAKER_CHECKER,
                requiredAction,
                token
        );

        if (!hasPermission) {
            throw new ForbiddenRequestException("Unauthorized. User does not have permission complete the request.");
        }
    }

    private void executeApprovedRequest(MakerCheckerRequest request) {
        GenericResponse executionResponse = makerCheckerRequestForwardingService.forward(request);

        log.info("Executed maker checker request {} for operation {} with response status {}",
                request.getId(),
                request.getOperationKey(),
                executionResponse != null ? executionResponse.getStatus() : "null");
    }

    private void notifyLoanApplication(MakerCheckerRequest request, String message) {
        if (!OperationKeys.LOAN_APPLICATION_CREATE.equals(request.getOperationKey())) {
            return;
        }

        try {
            LoanApplicationDTO loanApplicationDTO = objectMapper.readValue(request.getRequestBody(), LoanApplicationDTO.class);
            customerNotificationPublisher.sendAll(loanApplicationDTO.getPhoneNumber(), message);
        } catch (Exception e) {
            log.error("Failed to publish maker checker loan application notification for request {}",
                    request.getId(),
                    e);
        }
    }
}
