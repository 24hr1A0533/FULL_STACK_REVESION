package com.example.food.DAO;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Component;

import com.example.food.Model.FoodEntity;
import com.example.food.Repository.FoodRepository;

          @Component 
public class FoodDao {
  private final FoodRepository repository;

  public FoodDao(FoodRepository repository) {
    this.repository = repository;
  }

  public FoodEntity addOrder(FoodEntity food) {
    return repository.save(food);
  }

  public List<FoodEntity> displayAll(){
    return repository.findAll();
  }

  public FoodEntity getOrderById(Integer id ){
    return repository.findById(id).orElse(null);
  }

  public FoodEntity updateOrder(Integer id ,FoodEntity food){
    food.setId(id);
    return repository.save(food);
  }

  public void deleteOrder(Integer id ){
    repository.deleteById(id);

  }

  public List<FoodEntity> displayCustomer(String name){
   return repository.findByCustomerName(name);
  }

  




}
