package com.example.food.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.food.Model.FoodEntity;
import com.example.food.Service.FoodService;
@CrossOrigin (origins = "*")
@RestController 
@RequestMapping("/api")

public class FoodController {

  private FoodService service;
  

  public FoodController(FoodService service) {
    this.service = service;
  }

  @GetMapping ("/allOrder")
  public List<FoodEntity> display(){
    return service.displayAll();
  }

  @PostMapping ("/add")
  public FoodEntity addFood(@RequestBody FoodEntity food){
    return service.addOrder(food);
  }

  @GetMapping("/order/{id}")
  public FoodEntity getOrderById(@PathVariable  Integer id){
    return service.getOrderById(id);
  }

  @PutMapping ("/update/{id}")
  public FoodEntity updateOrder(@PathVariable Integer id , @RequestBody FoodEntity food){
    return service.updateOrder(id, food);
  }

  @DeleteMapping("/delete/{id}") 
  public String deleteOrder(@PathVariable Integer id ){
    try{
      service.deleteOrder(id);
      return "deleted successfully";
    }catch(Exception e ){
      return "something wrong";
    }

  }

  @GetMapping("/name")
  public List<FoodEntity> displayCustomer(@RequestParam String name){
    return service.displayCustomer(name);

  }





  
}
