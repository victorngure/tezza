package com.tezza.userservice.dao;

import com.tezza.userservice.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerDao extends JpaRepository<Customer, Long>, JpaSpecificationExecutor<Customer> {
    boolean existsByNationalId(String nationalId);

    boolean existsByPhoneNumber(String phoneNumber);
}
