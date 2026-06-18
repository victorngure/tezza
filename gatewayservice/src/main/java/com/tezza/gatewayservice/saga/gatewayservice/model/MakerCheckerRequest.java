package com.tezza.gatewayservice.saga.gatewayservice.model;

import com.tezza.gatewayservice.shared.generic.GenericModel;
import jakarta.persistence.*;

import java.util.Date;

@Entity
@Table(name = "maker_checker_request")
public class MakerCheckerRequest extends GenericModel {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "maker_checker_request_seq")
    @SequenceGenerator(
            name = "maker_checker_request_seq",
            sequenceName = "maker_checker_request_sequence",
            allocationSize = 1
    )
    private Long id;
    private String operationKey;
    private String module;
    private String operation;
    private String apiRoute;
    private String targetService;
    private String httpMethod;
    private Integer totalSteps;
    private Integer levelOrder;
    private String requestHash;
    private String status;
    @Column(name = "request_body", columnDefinition = "TEXT")
    private String requestBody;
    private String requesterName;

    public MakerCheckerRequest() {
        //
    }

    public MakerCheckerRequest(Date createdAt, Date modifiedAt, String createdBy,
                               String modifiedBy, Long id, String operationKey,
                               String module, String operation, String apiRoute,
                               String targetService, String httpMethod, Integer totalSteps, Integer levelOrder, String requestHash, String status,
                               String requestBody, String requesterName) {
        super(createdAt, modifiedAt, createdBy, modifiedBy);
        this.id = id;
        this.operationKey = operationKey;
        this.module = module;
        this.operation = operation;
        this.apiRoute = apiRoute;
        this.targetService = targetService;
        this.httpMethod = httpMethod;
        this.totalSteps = totalSteps;
        this.levelOrder = levelOrder;
        this.requestHash = requestHash;
        this.status = status;
        this.requestBody = requestBody;
        this.requesterName = requesterName;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getOperationKey() {
        return operationKey;
    }

    public void setOperationKey(String operationKey) {
        this.operationKey = operationKey;
    }

    public String getModule() {
        return module;
    }

    public void setModule(String module) {
        this.module = module;
    }

    public String getOperation() {
        return operation;
    }

    public void setOperation(String operation) {
        this.operation = operation;
    }

    public String getApiRoute() {
        return apiRoute;
    }

    public void setApiRoute(String apiRoute) {
        this.apiRoute = apiRoute;
    }

    public String getTargetService() {
        return targetService;
    }

    public void setTargetService(String targetService) {
        this.targetService = targetService;
    }

    public String getHttpMethod() {
        return httpMethod;
    }

    public void setHttpMethod(String httpMethod) {
        this.httpMethod = httpMethod;
    }

    public Integer getTotalSteps() {
        return totalSteps;
    }

    public void setTotalSteps(Integer totalSteps) {
        this.totalSteps = totalSteps;
    }

    public Integer getLevelOrder() {
        return levelOrder;
    }

    public void setLevelOrder(Integer levelOrder) {
        this.levelOrder = levelOrder;
    }

    public String getRequestHash() {
        return requestHash;
    }

    public void setRequestHash(String requestHash) {
        this.requestHash = requestHash;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getRequestBody() {
        return requestBody;
    }

    public void setRequestBody(String requestBody) {
        this.requestBody = requestBody;
    }

    public String getRequesterName() {
        return requesterName;
    }

    public void setRequesterName(String requesterName) {
        this.requesterName = requesterName;
    }
}
