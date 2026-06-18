package com.mwananchigo.communicationservice.shared.generic;

import org.springframework.http.HttpStatus;

public class GenericResponse<T> {
    private Integer responseCode;
    private String status;
    private String message;
    private T data;

    public GenericResponse() {
    }

    public GenericResponse(int responseCode, String status, String message, T data) {
        this.responseCode = responseCode;
        this.status = status;
        this.message = message;
        this.data = data;
    }

    public static <T> GenericResponse<T> success(String message, T data) {
        return new GenericResponse<>(HttpStatus.OK.value(), "success", message, data);
    }

    public static <T> GenericResponse<T> error(HttpStatus status, String message, T data) {
        return new GenericResponse<>(status.value(), "error", message, data);
    }

    public Integer getResponseCode() {
        return responseCode;
    }

    public void setResponseCode(Integer responseCode) {
        this.responseCode = responseCode;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }
}