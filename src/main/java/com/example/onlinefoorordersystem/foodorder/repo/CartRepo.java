package com.example.onlinefoorordersystem.foodorder.repo;

import com.example.onlinefoorordersystem.foodorder.entity.Cart;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CartRepo extends JpaRepository<Cart, Long> {
}