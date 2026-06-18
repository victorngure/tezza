package com.tezza.gatewayservice.saga.ussdservice.dto;

import lombok.*;

import java.util.Date;

@ToString
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UssdSessionDTO {
    private Long id;
    private String sessionId;
    private String phoneNumber;
    private String imsi;
    private String ussdString;
    private String token;
    public String allServices;
    private String service;
    private String category;
    public String allCategories;
    private String product;
    public String allProducts;
    private String merchant;
    public Date createdAt;
    public Date modifiedAt;
}