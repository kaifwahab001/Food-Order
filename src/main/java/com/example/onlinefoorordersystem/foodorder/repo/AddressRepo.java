package com.example.onlinefoorordersystem.foodorder.repo;

import com.example.onlinefoorordersystem.foodorder.entity.Address;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AddressRepo extends JpaRepository<Address, Long> {

}
