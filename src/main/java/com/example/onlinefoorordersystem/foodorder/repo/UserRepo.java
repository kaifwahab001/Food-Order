package com.example.onlinefoorordersystem.foodorder.repo;

import com.example.onlinefoorordersystem.foodorder.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepo extends JpaRepository<User, Long> {

    User findByEmail(String userName);
}