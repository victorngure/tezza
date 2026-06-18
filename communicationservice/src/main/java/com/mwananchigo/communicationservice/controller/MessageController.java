package com.mwananchigo.communicationservice.controller;

import com.mwananchigo.communicationservice.criteria.MessageCriteria;
import com.mwananchigo.communicationservice.dto.MessageDTO;
import com.mwananchigo.communicationservice.service.MessageService;
import com.mwananchigo.communicationservice.shared.generic.GenericResponse;
import com.mwananchigo.communicationservice.integrations.vaspro.dto.SMSResultDTO;
import com.mwananchigo.communicationservice.shared.pagination.PaginatorUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping({"/api/messages"})
public class MessageController {
    private final Logger log = LoggerFactory.getLogger(MessageController.class);
    private final MessageService messageService;

    public MessageController(MessageService messageService) {
        this.messageService = messageService;
    }

    @PostMapping
    public ResponseEntity<?> createMessage(@RequestBody MessageDTO messageDTO) {
        log.info("REST request to save Message: {}", messageDTO);
        MessageDTO result = messageService.save(messageDTO);
        return ResponseEntity.ok(GenericResponse.success("Message created successfully.", result));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateMessage(@PathVariable Long id, @RequestBody MessageDTO messageDTO) {
        log.info("REST request to update Message: {}", id);
        MessageDTO result = messageService.update(id, messageDTO);
        return ResponseEntity.ok(GenericResponse.success("Message updated successfully.", result));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getMessage(@PathVariable Long id) {
        log.info("REST request to get Message: {}", id);
        MessageDTO result = messageService.findOne(id);
        return ResponseEntity.ok(GenericResponse.success(null, result));
    }

    @GetMapping
    public ResponseEntity<?> getAllMessages(MessageCriteria criteria, @PageableDefault Pageable pageable) {
        log.info("REST request to get Messages by criteria: {}", criteria);
        Page<MessageDTO> page = messageService.findByCriteria(criteria, pageable);
        return ResponseEntity.ok(GenericResponse.success(null, PaginatorUtil.toPagedResponse(page)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteMessage(@PathVariable Long id) {
        log.info("REST request to delete Message: {}", id);
        messageService.delete(id);
        return ResponseEntity.ok(GenericResponse.success("Request deleted successfully.", null));
    }

    @PutMapping("/{id}/read")
    public ResponseEntity<?> markMessageAsRead(@PathVariable Long id) {
        log.info("REST request to mark Message as read: {}", id);
        MessageDTO result = messageService.markAsRead(id);
        return ResponseEntity.ok(GenericResponse.success("Message marked as read successfully.", result));
    }

    @PutMapping("/read-all")
    public ResponseEntity<?> markAllMessagesAsRead(@RequestParam String phoneNumber) {
        log.info("REST request to mark all Messages as read for phoneNumber: {}", phoneNumber);
        int updatedCount = messageService.markAllAsRead(phoneNumber);
        return ResponseEntity.ok(
                GenericResponse.success(
                        "Messages marked as read successfully.",
                        Map.of("phoneNumber", phoneNumber, "updatedCount", updatedCount)
                )
        );
    }

    @PostMapping("/results")
    public ResponseEntity<?> results(@RequestBody SMSResultDTO smsResultDTO) {
        log.info("REST request to save Message result: {}", smsResultDTO);
        messageService.processResultCallback(smsResultDTO);
        return ResponseEntity.ok(GenericResponse.success("Request processed successfully.", null));
    }
}
