package com.mwananchigo.communicationservice.service;

import com.mwananchigo.communicationservice.criteria.MessageCriteria;
import com.mwananchigo.communicationservice.dao.MessageDao;
import com.mwananchigo.communicationservice.dto.MessageDTO;
import com.mwananchigo.communicationservice.mapper.MessageMapper;
import com.mwananchigo.communicationservice.model.Message;
import com.mwananchigo.communicationservice.shared.constants.Constants;
import com.mwananchigo.communicationservice.specification.MessageSpecification;
import com.mwananchigo.communicationservice.integrations.vaspro.dto.SMSResultDTO;
import jakarta.persistence.EntityNotFoundException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class MessageService {
    private final Logger log = LoggerFactory.getLogger(MessageService.class);

    private final MessageDao messageDao;
    private final MessageMapper messageMapper;

    public MessageService(
            MessageDao messageDao,
            MessageMapper messageMapper) {
        this.messageDao = messageDao;
        this.messageMapper = messageMapper;
    }

    public MessageDTO save(MessageDTO messageDTO) {
        log.debug("Request to save Message request: {}", messageDTO);
        if (messageDTO.getChannel() == null || messageDTO.getChannel().isBlank()) {
            messageDTO.setChannel(Constants.SMS_CHANNEL);
        }
        if (messageDTO.getRead() == null) {
            messageDTO.setRead(false);
        }

        Message message = messageMapper.toEntity(messageDTO);
        message = messageDao.save(message);
        messageDTO = messageMapper.toDto(message);

        return messageDTO;
    }

    public MessageDTO update(Long id, MessageDTO messageDTO) {
        if (id == null) {
            throw new IllegalArgumentException("Message ID must not be null for update.");
        }
        if (!messageDao.existsById(id)) {
            throw new EntityNotFoundException("Message not found with id: " + id);
        }
        Message existingMessage = messageDao.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Message not found with id: " + id));

        if (messageDTO.getChannel() == null || messageDTO.getChannel().isBlank()) {
            messageDTO.setChannel(Constants.SMS_CHANNEL);
        }
        if (messageDTO.getRead() == null) {
            messageDTO.setRead(existingMessage.getRead());
        }
        if (messageDTO.getReadAt() == null) {
            messageDTO.setReadAt(existingMessage.getReadAt());
        }

        messageDTO.setId(id);
        Message message = messageMapper.toEntity(messageDTO);
        message = messageDao.save(message);
        return messageMapper.toDto(message);
    }

    @Transactional(readOnly = true)
    public MessageDTO findOne(Long id) {
        log.debug("Request to get Message: {}", id);
        Message message = messageDao.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Message not found with id: " + id));
        return messageMapper.toDto(message);
    }

    @Transactional(readOnly = true)
    public Page<MessageDTO> findByCriteria(MessageCriteria criteria, Pageable pageable) {
        log.debug("Request to get Messages by criteria: {}", criteria);
        Specification<Message> specification = MessageSpecification.byCriteria(criteria);
        return messageDao.findAll(specification, pageable)
                .map(messageMapper::toDto)
                .map(this::sanitizeForListView);
    }

    public void delete(Long id) {
        log.debug("Request to delete Message: {}", id);
        if (!messageDao.existsById(id)) {
            throw new EntityNotFoundException("Message not found with id: " + id);
        }
        messageDao.deleteById(id);
    }

    public MessageDTO markAsRead(Long id) {
        log.debug("Request to mark Message as read: {}", id);
        Message message = messageDao.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Message not found with id: " + id));

        if (!Boolean.TRUE.equals(message.getRead())) {
            message.setRead(true);
            message.setReadAt(LocalDateTime.now());
            message = messageDao.save(message);
        }

        return messageMapper.toDto(message);
    }

    public int markAllAsRead(String phoneNumber) {
        log.debug("Request to mark all Messages as read for phoneNumber: {}", phoneNumber);
        if (phoneNumber == null || phoneNumber.isBlank()) {
            throw new IllegalArgumentException("Phone number must not be blank.");
        }
        return messageDao.markAllAsReadByPhoneNumber(phoneNumber, LocalDateTime.now(), Constants.FCM_CHANNEL);
    }

    public void processResultCallback(SMSResultDTO smsResultDTO) {
        if (smsResultDTO == null || smsResultDTO.getCorrelator() == null || smsResultDTO.getCorrelator().isEmpty()) {
            throw new IllegalArgumentException("Correlator cannot be null or empty in SMS result callback");
        }

        Message message = messageDao.findFirstByRequestIdAndStatus(smsResultDTO.getCorrelator(), Constants.PROCESSING)
                .orElseThrow(() -> new EntityNotFoundException("Message not found with request ID: " + smsResultDTO.getCorrelator() + " and status: " + Constants.PROCESSING));

        message.setStatus(Constants.DELIVERED);
        message.setCallbackPayload(smsResultDTO.toString());

        update(message.getId(), messageMapper.toDto(message));
    }

    public List<Message> getPendingNotifications() {
        return messageDao.findTop500ByStatusAndRetryCountLessThan(Constants.PENDING, 10);
    }

    private MessageDTO sanitizeForListView(MessageDTO messageDTO) {
        MessageDTO sanitized = new MessageDTO();
        sanitized.setId(messageDTO.getId());
        sanitized.setPhoneNumber(messageDTO.getPhoneNumber());
        sanitized.setMessage(messageDTO.getMessage());
        sanitized.setStatus(messageDTO.getStatus());
        sanitized.setChannel(messageDTO.getChannel());
        sanitized.setRead(messageDTO.getRead());
        sanitized.setReadAt(messageDTO.getReadAt());
        sanitized.setCreatedAt(messageDTO.getCreatedAt());
        return sanitized;
    }
}
