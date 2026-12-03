package com.example.product.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.product.Model.Product;

public interface ProductRepository extends JpaRepository<Product,Integer> {
  
  
}
 