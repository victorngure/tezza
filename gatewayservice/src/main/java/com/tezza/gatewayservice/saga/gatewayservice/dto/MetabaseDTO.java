package com.tezza.gatewayservice.saga.gatewayservice.dto;

public class MetabaseDTO {
    private String iframeUrl;

    public MetabaseDTO() {
    }

    public MetabaseDTO(String iframeUrl) {
        this.iframeUrl = iframeUrl;
    }

    public String getIframeUrl() { return iframeUrl; }
    public void setIframeUrl(String iframeUrl) { this.iframeUrl = iframeUrl; }
}
