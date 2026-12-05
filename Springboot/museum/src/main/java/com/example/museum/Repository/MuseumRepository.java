package com.example.museum.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.museum.Model.MuseumEntity;

public interface  MuseumRepository extends JpaRepository<MuseumEntity,Integer>{
  
}
