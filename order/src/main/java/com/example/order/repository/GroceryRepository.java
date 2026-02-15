package com.example.order.repository;

import com.example.order.entitity.Customer;
import com.example.order.entitity.Grocery;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface GroceryRepository extends JpaRepository<Grocery,Long> {

    Optional<Grocery> findByName(String name);
}
