package com.example.onlinefoorordersystem.foodorder.request;

import com.example.onlinefoorordersystem.foodorder.entity.Address;
import com.example.onlinefoorordersystem.foodorder.entity.ContactInformation;
import lombok.Data;

import java.util.List;

@Data
public class CreateRestaurantRequest {

    private Long id;
    private String name;
    private String description;
    private String cuisineType;
    private Address address;
    private ContactInformation information;
    private String openingHour;
    private List<String> images;


}
