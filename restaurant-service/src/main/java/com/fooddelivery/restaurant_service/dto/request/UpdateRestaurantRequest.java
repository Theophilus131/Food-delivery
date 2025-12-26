package com.fooddelivery.restaurant_service.dto.request;

import com.fooddelivery.restaurant_service.dto.MenuItemDto;
import lombok.Data;

import java.util.List;

@Data
public class UpdateRestaurantRequest {
    private String name;
    private String address;
    private String phoneNumber;
    private String description;
    private String category;
    private List<MenuItemDto> menuItems;
}
