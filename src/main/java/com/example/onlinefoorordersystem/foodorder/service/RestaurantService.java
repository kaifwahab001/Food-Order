package com.example.onlinefoorordersystem.foodorder.service;


import com.example.onlinefoorordersystem.foodorder.dto.RestaurantDto;
import com.example.onlinefoorordersystem.foodorder.entity.Restaurant;
import com.example.onlinefoorordersystem.foodorder.entity.User;
import com.example.onlinefoorordersystem.foodorder.request.CreateRestaurantRequest;

import java.util.List;

public interface RestaurantService {

    public Restaurant createRestaurant(CreateRestaurantRequest req , User user);

    public Restaurant updateRestaurant(Long restaurantId,CreateRestaurantRequest updatedReq ) throws Exception;

    public void deleteRestaurant(Long restaurantId) throws Exception;

    public List<Restaurant> getAllRestaurant();

    public List<Restaurant> searchRestaurant();

    public Restaurant findRestaurantById(Long id ) throws Exception;

    public Restaurant findRestaurantByUserId(Long useId ) throws Exception;

    public RestaurantDto favouritesResturant(Long restaurantId , User user ) throws Exception;


    public Restaurant updateRestaurantStatus(Long id ) throws Exception;

}
