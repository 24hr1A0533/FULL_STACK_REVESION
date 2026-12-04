package com.example.food.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.food.Model.FoodEntity;

public interface FoodRepository extends JpaRepository<FoodEntity,Integer> {
  
  List<FoodEntity> findByCustomerName(String customerName);

}
