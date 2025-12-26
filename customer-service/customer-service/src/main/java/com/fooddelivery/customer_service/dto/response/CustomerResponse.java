package com.fooddelivery.customer_service.dto.response;

import lombok.Data;

@Data
public class CustomerResponse {
    private Long id;
    private String fullName;
    private String email;
    private String phoneNumber;
    private String address;
}
