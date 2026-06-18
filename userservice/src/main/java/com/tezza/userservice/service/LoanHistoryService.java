package com.tezza.userservice.service;

import com.tezza.userservice.criteria.LoanHistoryCriteria;
import com.tezza.userservice.dao.LoanHistoryDao;
import com.tezza.userservice.dao.UserDao;
import com.tezza.userservice.dto.LoanHistoryDTO;
import com.tezza.userservice.dto.LoanHistoryRequestDTO;
import com.tezza.userservice.dto.UserDTO;
import com.tezza.userservice.integration.dynamics.response.LoanHistoryResponseBuilder;
import com.tezza.userservice.mapper.LoanHistoryMapper;
import com.tezza.userservice.mapper.UserMapper;
import com.tezza.userservice.model.LoanHistory;
import com.tezza.userservice.shared.constants.Constants;
import com.tezza.userservice.shared.exceptions.BadRequestException;
import com.tezza.userservice.specification.LoanHistorySpecification;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class LoanHistoryService {
    private static final Logger log = LoggerFactory.getLogger(LoanHistoryService.class);

    private final LoanHistoryResponseBuilder loanHistoryResponseBuilder;
    private final LoanHistoryMapper loanHistoryMapper;
    private final LoanHistoryDao loanHistoryDao;
    private final UserMapper userMapper;
    private final UserDao userDao;

    public LoanHistoryService(
            LoanHistoryResponseBuilder loanHistoryResponseBuilder,
            LoanHistoryMapper loanHistoryMapper,
            LoanHistoryDao loanHistoryDao,
            UserMapper userMapper,
            UserDao userDao
    ) {
        this.loanHistoryResponseBuilder = loanHistoryResponseBuilder;
        this.loanHistoryMapper = loanHistoryMapper;
        this.loanHistoryDao = loanHistoryDao;
        this.userMapper = userMapper;
        this.userDao = userDao;
    }

    public ResponseEntity<?> processResponse(String responseBody, LoanHistoryRequestDTO loanHistoryRequestDTO) {
        log.info("Processing response for loanHistoryRequestDTO: {}", loanHistoryRequestDTO);

        LoanHistoryDTO loanHistoryDTO = loanHistoryResponseBuilder.parse(responseBody, Constants.LOANHISTORYREQUEST);
        if(loanHistoryDTO == null) {
            log.error("Failed to parse loan history details from response.");
            return ResponseEntity.status(404).body("Loan history not found");
        }

        UserDTO userDTO = userDao.findByNationalId(loanHistoryRequestDTO.getNationalId())
                .map(userMapper::toDto)
                .orElseThrow(() -> new BadRequestException("User not found."));

        int rows = loanHistoryDao.deactivateByUserId(userDTO.getId());
        log.info("Deactivated {} existing loan history records for user ID: {}", rows, userDTO.getId());

        loanHistoryDTO.setUser(userDTO);
        loanHistoryDTO.setStatus(Constants.ACTIVE);
        return ResponseEntity.ok(save(loanHistoryDTO));
    }

    public LoanHistoryDTO save(LoanHistoryDTO loanHistoryDTO) {
        LoanHistory loanHistory = loanHistoryMapper.toEntity(loanHistoryDTO);
        loanHistory = loanHistoryDao.save(loanHistory);
        return loanHistoryMapper.toDto(loanHistory);
    }

    public LoanHistoryDTO update(LoanHistoryDTO loanHistoryDTO) {
        if (loanHistoryDTO.getId() == null) {
            throw new BadRequestException("LoanHistory ID must not be null for update.");
        }
        LoanHistory loanHistory = loanHistoryMapper.toEntity(loanHistoryDTO);
        loanHistory = loanHistoryDao.save(loanHistory);
        return loanHistoryMapper.toDto(loanHistory);
    }

    public Page<LoanHistoryDTO> findByCriteria(LoanHistoryCriteria criteria, Pageable pageable) {
        return loanHistoryDao.findAll(LoanHistorySpecification.byCriteria(criteria), pageable)
                .map(loanHistoryMapper::toDto);
    }

    public Optional<LoanHistoryDTO> findOne(Long id) {
        return loanHistoryDao.findById(id).map(loanHistoryMapper::toDto);
    }

    public void delete(Long id) {
        loanHistoryDao.deleteById(id);
    }

    public LoanHistoryDTO getLoanHistoryByUserIdAndStatus(Long userId, String status) {
        return loanHistoryDao.findFirstByUserIdAndStatus(userId, status)
                .map(loanHistoryMapper::toDtoWithoutUser)
                .orElse(null);
    }
}