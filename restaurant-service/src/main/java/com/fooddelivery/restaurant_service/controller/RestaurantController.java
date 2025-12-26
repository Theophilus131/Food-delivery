package com.fooddelivery.restaurant_service.controller;

import com.fooddelivery.restaurant_service.dto.RestaurantDto;
import com.fooddelivery.restaurant_service.dto.request.RestaurantRequest;
import com.fooddelivery.restaurant_service.dto.request.UpdateRestaurantRequest;
import com.fooddelivery.restaurant_service.service.RestaurantService;
import lombok.AllArgsConstructor;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/restaurants")
@AllArgsConstructor
public class RestaurantController {

    private final RestaurantService restaurantService;

    @PostMapping
    public RestaurantDto createRestaurant(@RequestBody RestaurantRequest restaurantRequest){
        return restaurantService.createRestaurant(restaurantRequest);
    }

    @GetMapping
    public List<RestaurantDto> getAllRestaurants(){
        return restaurantService.getAllRestaurants();
    }

    @GetMapping("/{id}")
    public RestaurantDto getRestaurants(@PathVariable Long id){
        return restaurantService.getRestaurantById(id);
    }

    @PutMapping("/{id}")
    public RestaurantDto updateRestaurant(
            @PathVariable Long id,
            @RequestBody UpdateRestaurantRequest request
    ){
        return restaurantService.updateRestaurant(id, request);

    }

    @DeleteMapping("/{id}")
    public String deleteRestaurant(@PathVariable Long id){
        restaurantService.deleteRestaurant(id);
        return "Restaurant deleted successfully";
    }

    @DeleteMapping("/{restaurantId}/menu/{menuItemId}")
    public String deleteMenuItem(@PathVariable Long restaurantId,
                                 @PathVariable Long menuItemId){
        restaurantService.deleteMenuItem(restaurantId, menuItemId);
        return "MenuItem deleted successfully";
    }
}
