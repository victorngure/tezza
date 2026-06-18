package com.mwananchigo.loanservice.service;

import com.mwananchigo.loanservice.controller.LoanProfileController;
import com.mwananchigo.loanservice.dao.LoanApplicationDao;
import com.mwananchigo.loanservice.dao.LoanContractDao;
import com.mwananchigo.loanservice.dao.RepaymentScheduleDao;
import com.mwananchigo.loanservice.dto.LoanApplicationDTO;
import com.mwananchigo.loanservice.dto.LoanContractDTO;
import com.mwananchigo.loanservice.dto.LoanProfileDTO;
import com.mwananchigo.loanservice.dto.RepaymentScheduleDTO;
import com.mwananchigo.loanservice.mapper.LoanApplicationMapper;
import com.mwananchigo.loanservice.mapper.LoanContractMapper;
import com.mwananchigo.loanservice.mapper.RepaymentScheduleMapper;
import com.mwananchigo.loanservice.security.JwtUtil;
import com.mwananchigo.loanservice.shared.constants.Constants;
import com.mwananchigo.loanservice.shared.exceptions.BadRequestException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LoanProfileService {
    private static final Logger log = LoggerFactory.getLogger(LoanProfileController.class);

    private final JwtUtil jwtUtil;
    private final LoanContractDao loanContractDao;
    private final LoanApplicationDao loanApplicationDao;
    private final LoanContractMapper loanContractMapper;
    private final RepaymentScheduleDao repaymentScheduleDao;
    private final LoanApplicationMapper loanApplicationMapper;
    private final RepaymentScheduleMapper repaymentScheduleMapper;

    public LoanProfileService(
            JwtUtil jwtUtil,
            LoanContractDao loanContractDao,
            LoanApplicationDao loanApplicationDao,
            LoanContractMapper loanContractMapper,
            RepaymentScheduleDao repaymentScheduleDao,
            LoanApplicationMapper loanApplicationMapper,
            RepaymentScheduleMapper repaymentScheduleMapper) {
        this.jwtUtil = jwtUtil;
        this.loanContractDao = loanContractDao;
        this.loanApplicationDao = loanApplicationDao;
        this.loanContractMapper = loanContractMapper;
        this.repaymentScheduleDao = repaymentScheduleDao;
        this.loanApplicationMapper = loanApplicationMapper;
        this.repaymentScheduleMapper = repaymentScheduleMapper;
    }

    public LoanProfileDTO getLoanProfile(String token) {
        log.info("Getting loan profile");

        if( token == null || token.isEmpty()) {
            log.error("Invalid token provided");
            throw new BadRequestException("Invalid token");
        }

        Long customerId = jwtUtil.getUserIdFromToken(token);
        if(customerId == null) {
            log.error("Could not extract customer ID from token");
            throw new BadRequestException("Invalid token: cannot extract customer ID");
        }

        LoanApplicationDTO loanApplicationDTO = loanApplicationMapper.toDto(
                loanApplicationDao.findTopByCustomerIdAndStatusNotInOrderByIdDesc(customerId, List.of(Constants.FAILED))
        );

        if(loanApplicationDTO == null) {
            log.error("No disbursed loan application found for customer ID: {}", customerId);
            return null;
        }

        LoanContractDTO loanContractDTO = loanContractMapper.toDto(
                loanContractDao.findByLoanApplicationId(loanApplicationDTO.getId())
        );

        List<RepaymentScheduleDTO> repaymentScheduleDTO = null;
        if(loanContractDTO != null && loanContractDTO.getId() != null) {
            repaymentScheduleDTO = repaymentScheduleMapper.toDto(
                    repaymentScheduleDao.findByLoanContractId(loanContractDTO.getId())
            );
        }

        return new LoanProfileDTO(loanApplicationDTO, loanContractDTO, repaymentScheduleDTO);
    }
}
