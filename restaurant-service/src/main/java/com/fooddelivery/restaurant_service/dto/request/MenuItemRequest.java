package com.fooddelivery.restaurant_service.dto.request;

import lombok.Data;

@Data
public class MenuItemRequest {
    private String name;
    private String description;
    private Double price;
    private boolean available;
}
