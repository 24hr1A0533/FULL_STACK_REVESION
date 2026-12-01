package com.example.task5.Controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.task5.model.Food;

@RestController
@RequestMapping("/foods")
public class FoodController {

    
    @GetMapping
    public String getAllFoods() {
        return "Displaying all food items";
    }

  
    @GetMapping("/{id}")
    public String getFoodById(@PathVariable int id) {
        return "Displaying food with ID: " + id;
    }

    
    @GetMapping("/category")
    public String getFoodByCategory(@RequestParam String name) {
        return "Displaying foods in category: " + name;
    }

    @PostMapping
    public String addFood(@RequestBody Food food) {
        return "Food Added Successfully: " + food.getFoodName();
    }

  
    @PutMapping("/{id}")
    public String updateFood(@PathVariable int id,
                             @RequestBody Food food) {
        return "Food with ID " + id + " updated successfully";
    }

    
    @DeleteMapping("/{id}")
    public String deleteFood(@PathVariable int id) {
        return "Food with ID " + id + " deleted successfully";
    }
}