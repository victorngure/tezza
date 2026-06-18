package com.mwananchigo.loanservice.service;

import com.mwananchigo.loanservice.criteria.CollectionReportCriteria;
import com.mwananchigo.loanservice.criteria.DisbursementReportCriteria;
import com.mwananchigo.loanservice.criteria.LoanRegisterCriteria;
import com.mwananchigo.loanservice.criteria.QualifiedTopupReportCriteria;
import com.mwananchigo.loanservice.dao.CollectionReportDao;
import com.mwananchigo.loanservice.dao.DisbursementReportDao;
import com.mwananchigo.loanservice.dao.LoanRegisterDao;
import com.mwananchigo.loanservice.dao.QualifiedTopupReportDao;
import com.mwananchigo.loanservice.model.views.CollectionReportView;
import com.mwananchigo.loanservice.model.views.DisbursementReportView;
import com.mwananchigo.loanservice.model.views.LoanRegisterView;
import com.mwananchigo.loanservice.model.views.QualifiedTopupReportView;
import com.mwananchigo.loanservice.specification.CollectionReportSpecification;
import com.mwananchigo.loanservice.specification.DisbursementReportSpecification;
import com.mwananchigo.loanservice.specification.LoanRegisterSpecification;
import com.mwananchigo.loanservice.specification.QualifiedTopupReportSpecification;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReportService {
    private static final Logger log = LoggerFactory.getLogger(ReportService.class);

    private final CollectionReportDao collectionReportDao;
    private final DisbursementReportDao disbursementReportDao;
    private final LoanRegisterDao loanRegisterDao;
    private final QualifiedTopupReportDao qualifiedTopupReportDao;

    public ReportService(
            CollectionReportDao collectionReportDao,
            DisbursementReportDao disbursementReportDao,
            LoanRegisterDao loanRegisterDao,
            QualifiedTopupReportDao qualifiedTopupReportDao) {
        this.collectionReportDao = collectionReportDao;
        this.disbursementReportDao = disbursementReportDao;
        this.loanRegisterDao = loanRegisterDao;
        this.qualifiedTopupReportDao = qualifiedTopupReportDao;
    }

    public List<LoanRegisterView> findByCriteria(LoanRegisterCriteria criteria) {
        log.info("LoanRegisterService: findByCriteria: {}", criteria);
        return loanRegisterDao.findAll(LoanRegisterSpecification.byCriteria(criteria));
    }

    public List<DisbursementReportView> findDisbursementReportByCriteria(DisbursementReportCriteria criteria) {
        log.info("DisbursementReportService: findByCriteria: {}", criteria);
        return disbursementReportDao.findAll(DisbursementReportSpecification.byCriteria(criteria));
    }

    public List<CollectionReportView> findCollectionReportByCriteria(CollectionReportCriteria criteria) {
        log.info("CollectionReportService: findByCriteria: {}", criteria);
        return collectionReportDao.findAll(CollectionReportSpecification.byCriteria(criteria));
    }

    public List<QualifiedTopupReportView> findQualifiedTopupReportByCriteria(QualifiedTopupReportCriteria criteria) {
        log.info("QualifiedTopupReportService: findByCriteria: {}", criteria);
        return qualifiedTopupReportDao.findAll(QualifiedTopupReportSpecification.byCriteria(criteria));
    }
}
