package com.example.onlinefoorordersystem.foodorder.repo;

import com.example.onlinefoorordersystem.foodorder.entity.Restaurant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RestaurantRepo extends JpaRepository<Restaurant, Long> {

    @Query("select r from Restaurant r where lower(r.name) like lower(concat('%',:query, '%'))" +
            "OR lower(r.cuisineType) like lower(concat('%',:query,''))")
    List<Restaurant> findBySearchQuery(String query);

    Restaurant findByOwnerId(Long userId);
}