package com.example.product.DAO;

import org.springframework.stereotype.Component;

import com.example.product.Model.Product;
import com.example.product.Repository.ProductRepository;
@Component 
public class ProductDao {
  private ProductRepository repository;

  public ProductDao(ProductRepository repository) {
    this.repository = repository;
  }

  public Product AddProduct(Product product){
    return repository.save(product);
  }
  
  
} 
