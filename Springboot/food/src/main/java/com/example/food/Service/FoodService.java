package com.example.food.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.food.DAO.FoodDao;
import com.example.food.Model.FoodEntity;
@Service 
public class FoodService {

  private FoodDao dao;

  public FoodService(FoodDao dao) {
    this.dao = dao;
  }

  public FoodEntity addOrder(FoodEntity food){
    return dao.addOrder(food);
  }

    public List<FoodEntity> displayAll(){
    return dao.displayAll();
  }

  public FoodEntity getOrderById(Integer id){
    return dao.getOrderById(id);
  }

  public FoodEntity updateOrder(Integer id,FoodEntity food){
    return dao.updateOrder(id, food);

  }

  public void  deleteOrder(Integer id ){
      dao.deleteOrder(id);
  }

  public List<FoodEntity> displayCustomer(String name){
    return dao.displayCustomer(name);

  }

  
  
  
}
