package com.example.product.Controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.product.Model.Product;
import com.example.product.Services.ProductServices;

@RestController 
@RequestMapping("/api")
public class ProductController {
  private ProductServices services;

  public ProductController(ProductServices services) {
    this.services = services;
  }

  @PostMapping ("/adding")
  public Product addProduct(@RequestBody Product product){
    return services.addProduct(product);
  }
  
  

  
} 
