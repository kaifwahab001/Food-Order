package com.example.onlinefoorordersystem.foodorder.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor

public class Food {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String food;

     private Long price;

     private String description;

     @ManyToOne
     private Category foodCategory;

     @Column(length = 10000)
     private List<String> images;


     private Boolean isAvalable;

     @ManyToOne
     private Restaurant restaurant;

     private boolean isVegetarian;

     private boolean isSessional;


     @ManyToMany
     private List<IngredientItems> ingredients = new ArrayList<>();

     private Date creationDate;


}

