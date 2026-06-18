package com.tezza.gatewayservice.saga.communicationservice.criteria;

import com.tezza.gatewayservice.shared.generic.GenericCriteria;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.filter.BooleanFilter;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.IntegerFilter;
import tech.jhipster.service.filter.LongFilter;
import tech.jhipster.service.filter.RangeFilter;
import tech.jhipster.service.filter.StringFilter;

import java.io.Serializable;
import java.time.LocalDateTime;

@ParameterObject
public class MessageCriteria extends GenericCriteria implements Serializable, Criteria {
    private static final long serialVersionUID = 1L;

    private LongFilter id;
    private StringFilter phoneNumber;
    private StringFilter fcmToken;
    private StringFilter message;
    private StringFilter status;
    private StringFilter channel;
    private LocalDateTimeFilter scheduledTime;
    private StringFilter requestPayload;
    private StringFilter responsePayload;
    private StringFilter callbackPayload;
    private StringFilter requestId;
    private IntegerFilter retryCount;
    private BooleanFilter read;
    private LocalDateTimeFilter readAt;
    private Boolean distinct;

    public MessageCriteria() {
        //
    }

    public MessageCriteria(MessageCriteria other) {
        if (other == null) {
            return;
        }
        this.id = other.id == null ? null : other.id.copy();
        this.phoneNumber = other.phoneNumber == null ? null : other.phoneNumber.copy();
        this.fcmToken = other.fcmToken == null ? null : other.fcmToken.copy();
        this.message = other.message == null ? null : other.message.copy();
        this.status = other.status == null ? null : other.status.copy();
        this.channel = other.channel == null ? null : other.channel.copy();
        this.scheduledTime = other.scheduledTime == null ? null : other.scheduledTime.copy();
        this.requestPayload = other.requestPayload == null ? null : other.requestPayload.copy();
        this.responsePayload = other.responsePayload == null ? null : other.responsePayload.copy();
        this.callbackPayload = other.callbackPayload == null ? null : other.callbackPayload.copy();
        this.requestId = other.requestId == null ? null : other.requestId.copy();
        this.retryCount = other.retryCount == null ? null : other.retryCount.copy();
        this.read = other.read == null ? null : other.read.copy();
        this.readAt = other.readAt == null ? null : other.readAt.copy();
        this.distinct = other.distinct;
    }

    @Override
    public MessageCriteria copy() {
        return new MessageCriteria(this);
    }

    public LongFilter getId() {
        return id;
    }

    public void setId(LongFilter id) {
        this.id = id;
    }

    public StringFilter getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(StringFilter phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public StringFilter getFcmToken() {
        return fcmToken;
    }

    public void setFcmToken(StringFilter fcmToken) {
        this.fcmToken = fcmToken;
    }

    public StringFilter getMessage() {
        return message;
    }

    public void setMessage(StringFilter message) {
        this.message = message;
    }

    public StringFilter getStatus() {
        return status;
    }

    public void setStatus(StringFilter status) {
        this.status = status;
    }

    public StringFilter getChannel() {
        return channel;
    }

    public void setChannel(StringFilter channel) {
        this.channel = channel;
    }

    public LocalDateTimeFilter getScheduledTime() {
        return scheduledTime;
    }

    public void setScheduledTime(LocalDateTimeFilter scheduledTime) {
        this.scheduledTime = scheduledTime;
    }

    public StringFilter getRequestPayload() {
        return requestPayload;
    }

    public void setRequestPayload(StringFilter requestPayload) {
        this.requestPayload = requestPayload;
    }

    public StringFilter getResponsePayload() {
        return responsePayload;
    }

    public void setResponsePayload(StringFilter responsePayload) {
        this.responsePayload = responsePayload;
    }

    public StringFilter getCallbackPayload() {
        return callbackPayload;
    }

    public void setCallbackPayload(StringFilter callbackPayload) {
        this.callbackPayload = callbackPayload;
    }

    public StringFilter getRequestId() {
        return requestId;
    }

    public void setRequestId(StringFilter requestId) {
        this.requestId = requestId;
    }

    public IntegerFilter getRetryCount() {
        return retryCount;
    }

    public void setRetryCount(IntegerFilter retryCount) {
        this.retryCount = retryCount;
    }

    public BooleanFilter getRead() {
        return read;
    }

    public void setRead(BooleanFilter read) {
        this.read = read;
    }

    public LocalDateTimeFilter getReadAt() {
        return readAt;
    }

    public void setReadAt(LocalDateTimeFilter readAt) {
        this.readAt = readAt;
    }

    public Boolean getDistinct() {
        return distinct;
    }

    public void setDistinct(Boolean distinct) {
        this.distinct = distinct;
    }

    public static class LocalDateTimeFilter extends RangeFilter<LocalDateTime> {
        private static final long serialVersionUID = 1L;

        public LocalDateTimeFilter() {
            //
        }

        public LocalDateTimeFilter(LocalDateTimeFilter filter) {
            super(filter);
        }

        @Override
        public LocalDateTimeFilter copy() {
            return new LocalDateTimeFilter(this);
        }
    }
}
