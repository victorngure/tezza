package com.tezza.userservice.service;

import com.tezza.userservice.criteria.CustomerReportCriteria;
import com.tezza.userservice.dao.CustomerReportDao;
import com.tezza.userservice.model.views.CustomerReport;
import com.tezza.userservice.specification.CustomerReportSpecification;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerReportService {
    private static final Logger log = LoggerFactory.getLogger(CustomerReportService.class);

    private final CustomerReportDao customerReportDao;

    public CustomerReportService(CustomerReportDao customerReportDao) {
        this.customerReportDao = customerReportDao;
    }

    public List<CustomerReport> findByCriteria(CustomerReportCriteria criteria) {
        log.info("CustomerReportService: findByCriteria: {}", criteria);
        return customerReportDao.findAll(CustomerReportSpecification.byCriteria(criteria));
    }
}
