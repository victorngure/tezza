package com.tezza.gatewayservice.saga.ussdservice.dto;

import java.util.Map;

public class UssdRequestDTO {
    private String menuName;
    private String msisdn;
    private String input;
    private Map<String, Object> params;

    public UssdRequestDTO(String menuName, String msisdn, String input, Map<String, Object> params) {
        this.menuName = menuName;
        this.msisdn = msisdn;
        this.input = input;
        this.params = params;
    }

    public String getMenuName() {
        return menuName;
    }

    public void setMenuName(String menuName) {
        this.menuName = menuName;
    }

    public String getMsisdn() {
        return msisdn;
    }

    public void setMsisdn(String msisdn) {
        this.msisdn = msisdn;
    }

    public String getInput() {
        return input;
    }

    public void setInput(String input) {
        this.input = input;
    }

    public Map<String, Object> getParams() {
        return params;
    }

    public void setParams(Map<String, Object> params) {
        this.params = params;
    }
}
