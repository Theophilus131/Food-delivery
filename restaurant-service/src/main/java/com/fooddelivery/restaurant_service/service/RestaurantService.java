package com.fooddelivery.restaurant_service.service;

import com.fooddelivery.restaurant_service.dto.RestaurantDto;
import com.fooddelivery.restaurant_service.dto.request.RestaurantRequest;
import com.fooddelivery.restaurant_service.dto.request.UpdateRestaurantRequest;
import com.fooddelivery.restaurant_service.model.MenuItem;
import com.fooddelivery.restaurant_service.model.Restaurant;
import com.fooddelivery.restaurant_service.repository.RestaurantRepository;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class RestaurantService {

    private final RestaurantRepository restaurantRepository;
    private final ModelMapper modelMapper;


    public RestaurantDto createRestaurant(RestaurantRequest restaurantRequest){
        Restaurant restaurant = modelMapper.map(restaurantRequest, Restaurant.class);

        if(restaurant.getMenuItems() != null){
            restaurant.getMenuItems()
                    .forEach(menuItem -> menuItem.setRestaurant(restaurant));

        }

        Restaurant saved = restaurantRepository.save(restaurant);
        return modelMapper.map(saved, RestaurantDto.class);

    }


    public List<RestaurantDto> getAllRestaurants(){
        return restaurantRepository.findAll()
                .stream()
                .map(restaurant -> modelMapper.map(restaurant, RestaurantDto.class))
                .collect(Collectors.toList());
    }

    public RestaurantDto getRestaurantById(Long id){
        return restaurantRepository.findById(id)
                .map(restaurant -> modelMapper.map(restaurant, RestaurantDto.class))
                .orElseThrow(() -> new RuntimeException("Restaurant not found"));
    }

    public RestaurantDto updateRestaurant(Long id, UpdateRestaurantRequest request){
        Restaurant restaurant = restaurantRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Restaurant not found"));

        restaurant.setName(request.getName());
        restaurant.setAddress(request.getAddress());
        restaurant.setPhoneNumber(request.getPhoneNumber());
        restaurant.setDescription(request.getDescription());
        restaurant.setCategory(request.getCategory());

       restaurant.getMenuItems().clear();

       if(request.getMenuItems() != null){
           List<MenuItem> newItems = request.getMenuItems()
                   .stream()
                   .map(itemDto -> {
                       MenuItem item = modelMapper.map(itemDto,MenuItem.class);
                       item.setRestaurant(restaurant);
                       return item;
                   })
                   .toList();

           restaurant.getMenuItems().addAll(newItems);
       }

       Restaurant updated = restaurantRepository.save(restaurant);
       return modelMapper.map(updated, RestaurantDto.class);
    }

    public void deleteRestaurant(Long id){
        restaurantRepository.deleteById(id);
    }

    public void deleteMenuItem(Long restaurantId,Long menuItemId){
        Restaurant restaurant = restaurantRepository.findById(restaurantId)
                .orElseThrow(() -> new RuntimeException("Restaurant not found"));

        restaurant.getMenuItems().removeIf(item -> item.getId().equals(menuItemId));
        restaurantRepository.save(restaurant);

    }


}


