package com.tezza.userservice.controller;

import com.tezza.userservice.criteria.ScoreCardCriteria;
import com.tezza.userservice.dto.ScoreCardDTO;
import com.tezza.userservice.service.ScoreCardService;
import com.tezza.userservice.shared.generic.GenericResponse;
import com.tezza.userservice.shared.pagination.PaginatorUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users/score-cards")
public class ScoreCardController {
    private static final Logger log = LoggerFactory.getLogger(ScoreCardController.class);

    private final ScoreCardService scoreCardService;


    public ScoreCardController(ScoreCardService scoreCardService) {
        this.scoreCardService = scoreCardService;
    }

    @PostMapping("")
    public ResponseEntity<?> save(@RequestBody ScoreCardDTO scoreCardDTO) {
        log.debug("REST request to save Score Card : {}", scoreCardDTO);
        return ResponseEntity.ok(GenericResponse.success(null, scoreCardService.save(scoreCardDTO)));
    }

    @GetMapping("")
    public ResponseEntity<?> getScoreCards(
            ScoreCardCriteria criteria,
            @PageableDefault Pageable pageable) {
        log.info("REST request to get ScoreCards by criteria : {}", criteria);

        Page<ScoreCardDTO> page = scoreCardService.findByCriteria(criteria, pageable);
        return ResponseEntity.ok(GenericResponse.success(null, PaginatorUtil.toPagedResponse(page)));
    }
}
