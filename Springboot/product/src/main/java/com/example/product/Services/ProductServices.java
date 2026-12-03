package com.example.product.Services;

import org.springframework.stereotype.Service;

import com.example.product.DAO.ProductDao;
import com.example.product.Model.Product;
@Service 
public class ProductServices {
  private ProductDao dao;

  public ProductServices(ProductDao dao) {
    this.dao = dao;
  }

  public Product addProduct(Product product){
    return dao.AddProduct(product);
  }
  
   
}
