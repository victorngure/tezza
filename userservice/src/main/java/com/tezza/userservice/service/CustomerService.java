package com.tezza.userservice.service;

import com.tezza.userservice.criteria.CustomerCriteria;
import com.tezza.userservice.dao.CustomerDao;
import com.tezza.userservice.dto.CustomerDTO;
import com.tezza.userservice.mapper.CustomerMapper;
import com.tezza.userservice.model.Customer;
import com.tezza.userservice.shared.exceptions.BadRequestException;
import com.tezza.userservice.shared.util.PhoneNumberCleaner;
import com.tezza.userservice.shared.util.PhoneNumberValidator;
import com.tezza.userservice.specification.CustomerSpecification;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@Service
@Transactional
public class CustomerService {
    private static final DateTimeFormatter CUSTOMER_NUMBER_DATE_FORMAT = DateTimeFormatter.ofPattern("yyMMdd");

    private final CustomerDao customerDao;
    private final CustomerMapper customerMapper;

    public CustomerService(CustomerDao customerDao, CustomerMapper customerMapper) {
        this.customerDao = customerDao;
        this.customerMapper = customerMapper;
    }

    public CustomerDTO save(CustomerDTO customerDTO) {
        validateMutableFields(customerDTO);
        if (!StringUtils.hasText(customerDTO.getNationalId())) {
            throw new BadRequestException("nationalId is required");
        }

        String nationalId = customerDTO.getNationalId().trim();
        String phoneNumber = cleanAndValidatePhoneNumber(customerDTO.getPhoneNumber());
        if (customerDao.existsByNationalId(nationalId)) {
            throw new BadRequestException("A customer with the supplied national ID already exists");
        }
        if (customerDao.existsByPhoneNumber(phoneNumber)) {
            throw new BadRequestException("A customer with the supplied phone number already exists");
        }

        Customer customer = customerMapper.toEntity(customerDTO);
        customer.setId(null);
        customer.setCustomerNumber(null);
        customer.setFullNames(customerDTO.getFullNames().trim());
        customer.setNationalId(nationalId);
        customer.setPhoneNumber(phoneNumber);
        customer.setStatus(customerDTO.getStatus().trim());

        customer = customerDao.save(customer);
        customer.setCustomerNumber("CUST-" + LocalDate.now().format(CUSTOMER_NUMBER_DATE_FORMAT) + "-" + customer.getId());
        return customerMapper.toDto(customerDao.save(customer));
    }

    public CustomerDTO update(Long id, CustomerDTO customerDTO) {
        validateMutableFields(customerDTO);
        Customer existing = customerDao.findById(id)
                .orElseThrow(() -> new BadRequestException("Customer not found"));

        if (customerDTO.getNationalId() != null
                && !existing.getNationalId().equals(customerDTO.getNationalId().trim())) {
            throw new BadRequestException("National ID cannot be updated");
        }
        if (customerDTO.getPhoneNumber() != null) {
            String requestedPhoneNumber = cleanAndValidatePhoneNumber(customerDTO.getPhoneNumber());
            if (!existing.getPhoneNumber().equals(requestedPhoneNumber)) {
                throw new BadRequestException("Phone number cannot be updated");
            }
        }

        existing.setFullNames(customerDTO.getFullNames().trim());
        existing.setDob(customerDTO.getDob());
        existing.setStatus(customerDTO.getStatus().trim());
        return customerMapper.toDto(customerDao.save(existing));
    }

    @Transactional(readOnly = true)
    public Page<CustomerDTO> findByCriteria(CustomerCriteria criteria, Pageable pageable) {
        Specification<Customer> specification = CustomerSpecification.byCriteria(criteria);
        return customerDao.findAll(specification, pageable).map(customerMapper::toDto);
    }

    @Transactional(readOnly = true)
    public long countByCriteria(CustomerCriteria criteria) {
        return customerDao.count(CustomerSpecification.byCriteria(criteria));
    }

    @Transactional(readOnly = true)
    public CustomerDTO findOne(Long id) {
        return customerDao.findById(id)
                .map(customerMapper::toDto)
                .orElseThrow(() -> new BadRequestException("Customer not found"));
    }

    private void validateMutableFields(CustomerDTO customerDTO) {
        if (customerDTO == null) {
            throw new BadRequestException("Customer data is required");
        }
        if (!StringUtils.hasText(customerDTO.getFullNames())) {
            throw new BadRequestException("fullNames is required");
        }
        if (customerDTO.getDob() == null || !customerDTO.getDob().isBefore(LocalDate.now())) {
            throw new BadRequestException("dob must be in the past");
        }
        if (!StringUtils.hasText(customerDTO.getStatus())) {
            throw new BadRequestException("status is required");
        }
    }

    private String cleanAndValidatePhoneNumber(String rawPhoneNumber) {
        String phoneNumber = PhoneNumberCleaner.clean(rawPhoneNumber);
        PhoneNumberValidator.ValidationResult validationResult =
                PhoneNumberValidator.validatePhoneNumber(phoneNumber);
        if (!validationResult.isValid()) {
            throw new BadRequestException(validationResult.getFailureReason());
        }
        return phoneNumber;
    }
}
