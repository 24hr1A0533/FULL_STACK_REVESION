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

import com.example.task5.model.Product;

@RestController 
@RequestMapping("/kishu")
public class ProductController {


  @GetMapping 
  public String getProductsall(){
    return "Display all products";
  }

  @GetMapping("/{id}") 
  public String search(@PathVariable int id){
    return "search product by id:"+id;
  }

  @PostMapping 
  public String adds(@RequestBody Product product){
    return "product added: "+product.getProduct_name();
  }

  @PutMapping 
  public String updateing(@RequestParam int id,@RequestBody Product product){
    return "updated :"+id;
  }

  @DeleteMapping("/{id}") 
  public String deleting(){
    return "deleted";
  }
}
