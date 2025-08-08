package com.example.onlinefoorordersystem.foodorder.entity;

import com.example.onlinefoorordersystem.foodorder.dto.RestaurantDto;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String fullName;

    private String email;

//    @JsonIgnore   // this creates issues while getting and setting so we need to use json property
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String password;

    @Enumerated(EnumType.STRING)
    private USER_ROLE role = USER_ROLE.ROLE_CUSTOMER;

    @JsonIgnore    // this is for net showing the orders list when I am fetching the user from db
    @OneToMany(cascade = CascadeType.ALL , mappedBy = "customer")
    private List<Order> orders = new ArrayList<>();


    // Embeddable entities are reusable objects that don’t have their own database identity but are part of another entity.
    @ElementCollection  // this is part of application but don't want to store in database
    private List<RestaurantDto> favourites = new ArrayList();

    @OneToMany(cascade = CascadeType.ALL , orphanRemoval = true)  // because if I want to delete the user the all address related to that user also be deleted
    // orphanRemoval means if there is no parent it will also be deleted
    private List<Address> addresses = new ArrayList<>();

}
