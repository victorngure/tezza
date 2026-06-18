package com.tezza.gatewayservice.saga.gatewayservice.criteria;

import com.tezza.gatewayservice.shared.generic.GenericCriteria;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.IntegerFilter;
import tech.jhipster.service.filter.LongFilter;
import tech.jhipster.service.filter.StringFilter;

import java.io.Serializable;

@ParameterObject
public class MakerCheckerRequestCriteria extends GenericCriteria implements Serializable, Criteria {
    private static final long serialVersionUID = 1L;

    private LongFilter id;
    private StringFilter operationKey;
    private StringFilter module;
    private StringFilter operation;
    private StringFilter apiRoute;
    private StringFilter targetService;
    private StringFilter httpMethod;
    private IntegerFilter totalSteps;
    private IntegerFilter levelOrder;
    private StringFilter requestHash;
    private StringFilter status;
    private StringFilter requestBody;
    private StringFilter requesterName;
    private Boolean distinct;

    public MakerCheckerRequestCriteria() {
        //
    }

    public MakerCheckerRequestCriteria(MakerCheckerRequestCriteria other) {
        super(other);
        if (other == null) {
            return;
        }

        this.id = other.id == null ? null : other.id.copy();
        this.operationKey = other.operationKey == null ? null : other.operationKey.copy();
        this.module = other.module == null ? null : other.module.copy();
        this.operation = other.operation == null ? null : other.operation.copy();
        this.apiRoute = other.apiRoute == null ? null : other.apiRoute.copy();
        this.targetService = other.targetService == null ? null : other.targetService.copy();
        this.httpMethod = other.httpMethod == null ? null : other.httpMethod.copy();
        this.totalSteps = other.totalSteps == null ? null : other.totalSteps.copy();
        this.levelOrder = other.levelOrder == null ? null : other.levelOrder.copy();
        this.requestHash = other.requestHash == null ? null : other.requestHash.copy();
        this.status = other.status == null ? null : other.status.copy();
        this.requestBody = other.requestBody == null ? null : other.requestBody.copy();
        this.requesterName = other.requesterName == null ? null : other.requesterName.copy();
        this.distinct = other.distinct;
    }

    @Override
    public MakerCheckerRequestCriteria copy() {
        return new MakerCheckerRequestCriteria(this);
    }

    public LongFilter getId() {
        return id;
    }

    public void setId(LongFilter id) {
        this.id = id;
    }

    public StringFilter getOperationKey() {
        return operationKey;
    }

    public void setOperationKey(StringFilter operationKey) {
        this.operationKey = operationKey;
    }

    public StringFilter getModule() {
        return module;
    }

    public void setModule(StringFilter module) {
        this.module = module;
    }

    public StringFilter getOperation() {
        return operation;
    }

    public void setOperation(StringFilter operation) {
        this.operation = operation;
    }

    public StringFilter getApiRoute() {
        return apiRoute;
    }

    public void setApiRoute(StringFilter apiRoute) {
        this.apiRoute = apiRoute;
    }

    public StringFilter getTargetService() {
        return targetService;
    }

    public void setTargetService(StringFilter targetService) {
        this.targetService = targetService;
    }

    public StringFilter getHttpMethod() {
        return httpMethod;
    }

    public void setHttpMethod(StringFilter httpMethod) {
        this.httpMethod = httpMethod;
    }

    public IntegerFilter getTotalSteps() {
        return totalSteps;
    }

    public void setTotalSteps(IntegerFilter totalSteps) {
        this.totalSteps = totalSteps;
    }

    public IntegerFilter getLevelOrder() {
        return levelOrder;
    }

    public void setLevelOrder(IntegerFilter levelOrder) {
        this.levelOrder = levelOrder;
    }

    public StringFilter getRequestHash() {
        return requestHash;
    }

    public void setRequestHash(StringFilter requestHash) {
        this.requestHash = requestHash;
    }

    public StringFilter getStatus() {
        return status;
    }

    public void setStatus(StringFilter status) {
        this.status = status;
    }

    public StringFilter getRequestBody() {
        return requestBody;
    }

    public void setRequestBody(StringFilter requestBody) {
        this.requestBody = requestBody;
    }

    public StringFilter getRequesterName() {
        return requesterName;
    }

    public void setRequesterName(StringFilter requesterName) {
        this.requesterName = requesterName;
    }

    public Boolean getDistinct() {
        return distinct;
    }

    public void setDistinct(Boolean distinct) {
        this.distinct = distinct;
    }
}
