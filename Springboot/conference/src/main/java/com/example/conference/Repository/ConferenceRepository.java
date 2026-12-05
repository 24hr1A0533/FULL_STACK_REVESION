package com.example.conference.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.conference.Model.ConferenceEntity;

public interface ConferenceRepository extends JpaRepository<ConferenceEntity,Integer> {

  
}
