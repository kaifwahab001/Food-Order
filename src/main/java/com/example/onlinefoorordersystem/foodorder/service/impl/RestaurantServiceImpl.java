package com.example.onlinefoorordersystem.foodorder.service.impl;

import com.example.onlinefoorordersystem.foodorder.dto.RestaurantDto;
import com.example.onlinefoorordersystem.foodorder.entity.Address;
import com.example.onlinefoorordersystem.foodorder.entity.Restaurant;
import com.example.onlinefoorordersystem.foodorder.entity.User;
import com.example.onlinefoorordersystem.foodorder.repo.AddressRepo;
import com.example.onlinefoorordersystem.foodorder.repo.RestaurantRepo;
import com.example.onlinefoorordersystem.foodorder.repo.UserRepo;
import com.example.onlinefoorordersystem.foodorder.request.CreateRestaurantRequest;
import com.example.onlinefoorordersystem.foodorder.service.RestaurantService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@AllArgsConstructor
public class RestaurantServiceImpl implements RestaurantService {

    private RestaurantRepo restaurantRepo;
    private UserRepo userRepo;
    private AddressRepo addressRepo;

    @Override
    public Restaurant createRestaurant(CreateRestaurantRequest req, User user) {
        Address address = addressRepo.save(req.getAddress());

        Restaurant restaurant = new Restaurant();
        restaurant.setName(req.getName());
        restaurant.setAddress(address);
        restaurant.setImages(req.getImages());
        restaurant.setDescription(req.getDescription());
        restaurant.setContactInformation(req.getInformation());
        restaurant.setCuisineType(req.getCuisineType());
        restaurant.setOpeningHour(req.getOpeningHour());
        restaurant.setRegistrationDate(LocalDateTime.now());
        restaurant.setOwner(user);

        return restaurantRepo.save(restaurant);
    }

    @Override
    public Restaurant updateRestaurant(Long restaurantId, CreateRestaurantRequest updatedReq) throws Exception {
        Restaurant restaurant = restaurantRepo.findById(restaurantId).orElseThrow();
        if(restaurant.getCuisineType()!=null){
            restaurant.setCuisineType(updatedReq.getCuisineType());
        }
        if(restaurant.getDescription()!=null){
            restaurant.setDescription(updatedReq.getDescription());
        }
        if(restaurant.getName()!=null){
            restaurant.setName(updatedReq.getName());
        }
        return restaurantRepo.save(restaurant);
    }

    @Override
    public void deleteRestaurant(Long restaurantId) throws Exception {
        Restaurant restaurant = findRestaurantById(restaurantId);
        restaurantRepo.delete(restaurant);
    }

    @Override
    public List<Restaurant> getAllRestaurant() {
        return List.of();
    }

    @Override
    public List<Restaurant> searchRestaurant() {
        return List.of();
    }

    @Override
    public Restaurant findRestaurantById(Long id) throws Exception {
        return null;
    }

    @Override
    public Restaurant findRestaurantByUserId(Long useId) throws Exception {
        return null;
    }

    @Override
    public RestaurantDto favouritesResturant(Long restaurantId, User user) throws Exception {
        return null;
    }

    @Override
    public Restaurant updateRestaurantStatus(Long id) throws Exception {
        return null;
    }
}
