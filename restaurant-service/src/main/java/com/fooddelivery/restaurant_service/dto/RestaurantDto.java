package com.fooddelivery.restaurant_service.dto;

import lombok.Data;

import java.util.List;

@Data
public class RestaurantDto {
    private Long id;
    private String name;
    private String address;
    private String phoneNumber;
    private String description;
    private String category;

    private List<MenuItemDto> menuItems;
}
