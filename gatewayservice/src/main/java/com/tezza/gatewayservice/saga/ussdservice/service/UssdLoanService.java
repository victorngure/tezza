package com.tezza.gatewayservice.saga.ussdservice.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import com.tezza.gatewayservice.saga.creditservice.service.CreditScoreService;
import com.tezza.gatewayservice.saga.loanservice.dto.LoanApplicationDTO;
import com.tezza.gatewayservice.saga.loanservice.dto.LoanProfileDTO;
import com.tezza.gatewayservice.saga.loanservice.dto.LoanRepaymentDTO;
import com.tezza.gatewayservice.saga.loanservice.service.LoanApplicationService;
import com.tezza.gatewayservice.saga.loanservice.service.LoanProfileService;
import com.tezza.gatewayservice.saga.loanservice.service.LoanRepaymentService;
import com.tezza.gatewayservice.saga.productservice.dto.QuoteDTO;
import com.tezza.gatewayservice.saga.productservice.service.QuoteService;
import com.tezza.gatewayservice.saga.userservice.criteria.UserCriteria;
import com.tezza.gatewayservice.saga.userservice.dto.ScoreCardDTO;
import com.tezza.gatewayservice.saga.userservice.service.ScoreCardService;
import com.tezza.gatewayservice.saga.userservice.service.UserService;
import com.tezza.gatewayservice.saga.ussdservice.model.UssdSession;
import com.tezza.gatewayservice.security.SecurityContextService;
import com.tezza.gatewayservice.shared.constants.Constants;
import com.tezza.gatewayservice.shared.utils.UssdInputTempData;
import org.springframework.data.domain.Pageable;
import tech.jhipster.service.filter.StringFilter;
import com.tezza.gatewayservice.shared.generic.GenericResponse;
import com.tezza.gatewayservice.shared.utils.SecurityUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.AbstractMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;


@Component
public class UssdLoanService {

    private static final Logger log = LoggerFactory.getLogger(UssdLoanService.class);

    // simple holder for quote summary parts returned to callers
    public record QuoteSummary(String repaymentPeriod, String interestRate, String chargeAmount,String monthlyRepaymentAmount) {}

    public record eligibleForTopUp(boolean eligibleForTopUp, BigDecimal eligibleAmount) {}

    private final ObjectMapper objectMapper;
    private final UssdAuthService ussdAuthService;
    private final UserService userService;
    private final ScoreCardService scoreCardService;
    private final CreditScoreService creditScoreService;
    public final LoanProfileService loanProfileService;
    public final LoanApplicationService loanApplicationService;
    public final LoanRepaymentService loanRepaymentService;
    public final QuoteService quoteService;
    public final SecurityContextService securityContextService;
    private final UssdInputTempData ussdInputTempData;

    public UssdLoanService(ObjectMapper objectMapper,
                           UssdAuthService ussdAuthService,
                           UserService userService,
                           ScoreCardService scoreCardService,
                           CreditScoreService creditScoreService,
                           LoanProfileService loanProfileService,
                           LoanApplicationService loanApplicationService,
                           LoanRepaymentService loanRepaymentService,
                           SecurityContextService securityContextService,
                           QuoteService  quoteService,
                           UssdInputTempData ussdInputTempData) {
        this.objectMapper = objectMapper;
        this.ussdAuthService = ussdAuthService;
        this.userService = userService;
        this.scoreCardService = scoreCardService;
        this.creditScoreService = creditScoreService;
        this.loanProfileService = loanProfileService;
        this.loanApplicationService = loanApplicationService;
        this.loanRepaymentService = loanRepaymentService;
        this.securityContextService = securityContextService;
        this.quoteService = quoteService;
        this.ussdInputTempData = ussdInputTempData;
    }

    public boolean getScoreCard(String userId, UssdSession session) {

        boolean scoreCardFound = false;
        try {

            SecurityUtils.setAuthToken(session.getUssdToken());
            ussdAuthService.getAuthInstance(session.getUssdToken());

            UserCriteria criteria = new UserCriteria();
            StringFilter userIdFilter = new StringFilter();
            userIdFilter.setEquals(userId);
            criteria.setUserId(userIdFilter);

            Pageable pageable = PageRequest.of(0, 1);

            GenericResponse<?> response = userService.findByCriteria(criteria, pageable);

            Long internalUserId = null;
            String nationalId = null;

            Object data = response == null ? null : response.getData();

            if (data != null) {
                try {
                    JsonNode node = objectMapper.valueToTree(data);

                    if (node.isArray() && !node.isEmpty()) node = node.get(0);

                    JsonNode content = node.path("content");
                    if (content.isArray() && !content.isEmpty()) node = content.get(0);

                    JsonNode idNode = node.path("id");
                    if (!idNode.isMissingNode() && !idNode.isNull()) {
                        if (idNode.canConvertToLong()) internalUserId = idNode.longValue();
                        else {
                            String txt = idNode.asText(null);
                            if (txt != null && !txt.isBlank()) {
                                try {
                                    internalUserId = Long.valueOf(txt);
                                } catch (Exception ignored) {
                                }
                            }
                        }
                    }

                    JsonNode nationalNode = node.path("nationalId");
                    if (!nationalNode.isMissingNode() && !nationalNode.isNull()) {
                        nationalId = nationalNode.asText(null);
                    }
                    // Check if ScoreCard is available. The service may throw an exception when not found
                    try {
                        ScoreCardDTO scoreCardDTO = scoreCardService.getUserScoreCard(internalUserId);
                        if (scoreCardDTO != null) {
                            //if (internalUserId != null) session.setUssdTempData(String.valueOf(internalUserId));
                            if (internalUserId != null) ussdInputTempData.setTempValue(session,"NUM",String.valueOf(internalUserId));
                            scoreCardFound = true;
                        } else {
                            creditScoreService.calculateLimit(nationalId, null);
                        }
                    }
                    catch (Exception e)
                    {
                        String msg = e.getMessage();
                        if (msg != null && msg.toLowerCase().contains("no score card found")) {
                            log.debug("Score card not found for user {}: calling user profile", internalUserId);
                            creditScoreService.calculateLimit(nationalId, null);
                        } else {
                            log.error("Error fetching score card for user {}: {}", internalUserId, e.getMessage());
                        }
                    }

                } catch (Exception e) {
                    log.warn("Failed to parse user response data for id extraction: {}", e.getMessage());
                }
            }
        }
        catch (Exception ex) {
            log.error("Error while fetching score card for userId={}: {}", userId, ex.getMessage());
        }
        return scoreCardFound;
    }


    public BigDecimal getLoanLimit(Long userId,String ussdToken)
    {
        SecurityUtils.setAuthToken(ussdToken);
        ussdAuthService.getAuthInstance(ussdToken);

        ScoreCardDTO scoreCardDTO = scoreCardService.getUserScoreCard(userId);
        return scoreCardDTO.getLimitAmount();
    }

    public Map.Entry<String, BigDecimal> getOutstandingLoan(String ussdToken) {
        log.info("Getting outstanding loan for user");

        String loanReference = "";
        BigDecimal outstandingLoan = BigDecimal.valueOf(0);

        SecurityUtils.setAuthToken(ussdToken);
        ussdAuthService.getAuthInstance(ussdToken);

        GenericResponse response = loanProfileService.getLoanProfile();

        try {
            LoanProfileDTO loanProfileDTO = objectMapper.convertValue(
                    response.getData(),
                    new TypeReference<LoanProfileDTO>() {}
            );

            log.info("Loan profile response: {}", loanProfileDTO);

            if (loanProfileDTO != null && loanProfileDTO.getLoanContract() != null) {
                String status = loanProfileDTO.getLoanContract().getStatus();

                log.info("Recieved loan contract status: {}", status);

                if (Constants.ACTIVE.equalsIgnoreCase(status)) {
                    String loanRef = loanProfileDTO.getLoanApplication().getLoanApplicationReference();
                    BigDecimal amt = loanProfileDTO.getLoanContract().getTotalOutstandingBalance();
                    if (amt != null) outstandingLoan = amt;
                    if (loanRef != null) loanReference = loanRef;
                }
            }
        } catch (Exception e) {
            log.warn("Failed to map loan profile to DTO: {}", e.getMessage());
        }
        return new AbstractMap.SimpleEntry<>(loanReference, outstandingLoan);
     }

    public eligibleForTopUp isEligibleForTopUp(String ussdToken)
    {
        boolean eligibleForTopUp = false;
        BigDecimal eligibleTopUpAmount = BigDecimal.valueOf(0);

        SecurityUtils.setAuthToken(ussdToken);
        ussdAuthService.getAuthInstance(ussdToken);

        GenericResponse<?> genericProfileResponse = loanProfileService.getLoanProfile();

        try {
            LoanProfileDTO loanProfileDTO = objectMapper.convertValue(genericProfileResponse.getData(), LoanProfileDTO.class);
            if (loanProfileDTO != null && loanProfileDTO.getLoanContract() != null) {
                String status = loanProfileDTO.getLoanContract().getStatus();
                Boolean canTopUp = loanProfileDTO.getLoanContract().getCanTopup();
                if ("ACTIVE".equalsIgnoreCase(status) && canTopUp) {
                    eligibleForTopUp =true;
                    eligibleTopUpAmount=loanProfileDTO.getLoanContract().getEligibleTopupAmount();
                }
            }
        } catch (Exception e) {
            log.warn("Failed to map loan profile to DTO: {}", e.getMessage());
        }
        return new eligibleForTopUp(eligibleForTopUp, eligibleTopUpAmount);
    }

    public BigDecimal amountToPayForTopUp(String msisdn) {
        //BigDecimal amountToPay = BigDecimal.valueOf(0);
        return BigDecimal.valueOf(0);
    }

    public void submitLoanApplication(String ussdToken, BigDecimal amount,String applicationType,String pin,String loanRef) {

        securityContextService.authenticateWithToken(ussdToken);

        LoanApplicationDTO loanApplicationDTO = new LoanApplicationDTO();
        loanApplicationDTO.setAmount(amount);
        if(applicationType.equalsIgnoreCase("TOP_UP"))
        {
            loanApplicationDTO.setPreviousLoanApplicationReference(loanRef);
        }
        loanApplicationDTO.setPin(pin);
        loanApplicationDTO.setLoanApplicationType(applicationType);
        loanApplicationService.save(loanApplicationDTO, ussdToken);

    }
    public GenericResponse<?> getQuote(BigDecimal amount,String ussdToken) {
        QuoteDTO quoteDTO = new QuoteDTO();
        quoteDTO.setAmountRequested(amount);
        return quoteService.save(quoteDTO, ussdToken);
    }

    //Calls quote service and returns a short summary string in the form "repayments Months and chargeAmount and chargeType".
    public QuoteSummary getQuoteSummary(BigDecimal amount, String ussdToken) {
        try {
            GenericResponse<?> resp = getQuote(amount, ussdToken);
            if (resp == null || resp.getData() == null)
                return new QuoteSummary("", "","","");

            Object data = resp.getData();
            Map<?, ?> map;
            if (data instanceof Map) {
                map = (Map<?, ?>) data;
            } else {
                map = objectMapper.convertValue(data, Map.class);
            }
            //Remove the decimal place if it is .0
            Function<Object, String> normalize = (obj) -> {
                if (obj == null) return "";
                String s = String.valueOf(obj).trim();
                s = s.replaceAll("\\.0+$", "");
                return s;
            };

            // tenure as a string minimal conversion
            String tenureStr = normalize.apply(map.get("tenure"));

            // repayment frequency -> decide suffix
            String tenureSuffix = "Months"; // default
            Object repaymentObj = map.get("repaymentFrequency");
            if (repaymentObj != null) {
                String rf = String.valueOf(repaymentObj).trim();
                if (rf.equalsIgnoreCase("Monthly"))
                {
                    tenureSuffix = "Months";
                }
                else if (rf.equalsIgnoreCase("Yearly") || rf.equalsIgnoreCase("Year")) {
                    tenureSuffix = "Years";
                } else {
                    String rfLower = rf.toLowerCase();
                    if (rfLower.contains("year") || rfLower.contains("annual") || rfLower.contains("yr")) tenureSuffix = "Years";
                    else if (rfLower.contains("month") || rfLower.contains("mo")) tenureSuffix = "Months";
                }
            }

            String tenurePart = tenureStr.isEmpty() ? "" : (tenureStr + tenureSuffix);

            // charge: read first charge if any, treat values as strings and normalize
            String interestCharge="";
            String chargeAmt="";
            String interestRate = normalize.apply(map.get("interestRate"));
            String monthlyRepaymentAmount = normalize.apply(map.get("monthlyRepaymentAmount"));

            Object chargesObj = map.get("charges");
            if (chargesObj instanceof List && !((List<?>) chargesObj).isEmpty()) {
                Object first = ((List<?>) chargesObj).get(0);
                if (first instanceof Map<?, ?> valuesObj) {
                    String type = normalize.apply(valuesObj.get("chargeType"));
                    String chargeAmount = normalize.apply(valuesObj.get("chargeValue"));
                    if (!interestRate.isEmpty()) interestCharge = interestRate + (type.isBlank() ? "" : type);
                    if (!chargeAmount.isEmpty()) chargeAmt = chargeAmount;

                }
            }
            return new QuoteSummary(tenurePart, interestCharge,chargeAmt,monthlyRepaymentAmount);
        } catch (Exception e) {
            log.warn("Failed to build quote summary: {}", e.getMessage());
            return new QuoteSummary("", "","","");
        }
    }

    public void loanRepaymentPayment(String msisdn, String loanReference,BigDecimal amount,String ussdToken)
    {
        try {
            SecurityUtils.setAuthToken(ussdToken);
            ussdAuthService.getAuthInstance(ussdToken);

            log.debug("Loan repayment values: {},{},{}", msisdn, loanReference, amount);

            LoanRepaymentDTO loanRepaymentDTO = new LoanRepaymentDTO();
            loanRepaymentDTO.setPhoneNumber(msisdn);
            loanRepaymentDTO.setLoanReference(loanReference);
            loanRepaymentDTO.setAmount(amount);

            log.info("Loan repayment Object: {}", loanRepaymentDTO);

            loanRepaymentService.save(loanRepaymentDTO);
        }
        catch (Exception e)
        {
            log.warn("Loan Repayment Failed: {}", e.getMessage());
        }
    }
}
