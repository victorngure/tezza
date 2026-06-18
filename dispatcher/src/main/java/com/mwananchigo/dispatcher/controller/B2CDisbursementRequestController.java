package com.mwananchigo.dispatcher.controller;

import com.mwananchigo.dispatcher.criteria.B2CDisbursementRequestCriteria;
import com.mwananchigo.dispatcher.dto.B2CDisbursementRequestDTO;
import com.mwananchigo.dispatcher.service.B2CDisbursementRequestService;
import com.mwananchigo.dispatcher.shared.generic.GenericResponse;
import com.mwananchigo.dispatcher.shared.pagination.PaginatorUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/b2c-disbursement-requests")
public class B2CDisbursementRequestController {
    private final Logger log = LoggerFactory.getLogger(B2CDisbursementRequestController.class);

    private final B2CDisbursementRequestService b2CDisbursementRequestService;

    public B2CDisbursementRequestController(B2CDisbursementRequestService b2CDisbursementRequestService) {
        this.b2CDisbursementRequestService = b2CDisbursementRequestService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getB2CDisbursementRequest(@PathVariable Long id) {
        log.info("REST request to get B2CDisbursementRequest : {}", id);
        B2CDisbursementRequestDTO result = b2CDisbursementRequestService.findOne(id);
        return ResponseEntity.ok(GenericResponse.success(null, result));
    }

    @GetMapping
    public ResponseEntity<?> getAllB2CDisbursementRequests(
            B2CDisbursementRequestCriteria criteria,
            @PageableDefault Pageable pageable
    ) {
        log.info("REST request to get B2CDisbursementRequests by criteria: {}", criteria);
        Page<B2CDisbursementRequestDTO> page = b2CDisbursementRequestService.findByCriteria(criteria, pageable);
        return ResponseEntity.ok(GenericResponse.success(null, PaginatorUtil.toPagedResponse(page)));
    }
}
