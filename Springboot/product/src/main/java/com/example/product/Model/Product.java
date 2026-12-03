package com.example.product.Model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

@Entity 
@Table (name="products")
public class Product {

        public Product(){
          
        }

  
          
        @Id 
        @GeneratedValue
        @Column (name="id")
        private Integer id;
        @Column (name="product_id", nullable = false)
        private Integer productId;
        @Column (nullable = false)
        private String product_name;
        @Column (nullable = false)
        private String category;
        @Column (nullable = false)
        private String brand;
        @Column (nullable = false)
        private Double price;
        @Column (nullable = false)
        private Integer quantity;
        private String supplier_name;
        private Boolean availability;
        public Product(Integer id, String product_name, String category, String brand, Double price, Integer quantity,
            String supplier_name, Boolean availability) {
          this.id = id;
          this.product_name = product_name;
          this.category = category;
          this.brand = brand;
          this.price = price;
          this.quantity = quantity;
          this.supplier_name = supplier_name;
          this.availability = availability;
        }
        public Integer getId() {
          return id;
        }
        public void setId(Integer id) {
          this.id = id;
        }
        public String getProduct_name() {
          return product_name;
        }
        public void setProduct_name(String product_name) {
          this.product_name = product_name;
        }
        public String getCategory() {
          return category;
        }
        public void setCategory(String category) {
          this.category = category;
        }
        public String getBrand() {
          return brand;
        }
        public void setBrand(String brand) {
          this.brand = brand;
        }
        public Double getPrice() {
          return price;
        }
        public void setPrice(Double price) {
          this.price = price;
        }
        public Integer getQuantity() {
          return quantity;
        }
        public void setQuantity(Integer quantity) {
          this.quantity = quantity;
        }
        public String getSupplier_name() {
          return supplier_name;
        }
        public void setSupplier_name(String supplier_name) {
          this.supplier_name = supplier_name;
        }
        public Boolean getAvailability() {
          return availability;
        }
        public void setAvailability(Boolean availability) {
          this.availability = availability;
        }

        @PrePersist
        private void assignProductId() {
          productId = id;
        }

        
        
          

        


  
}
