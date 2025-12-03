package com.manuel.bases.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.manuel.bases.model.entity.Dog;
import com.manuel.bases.model.entity.Dog.DogId;

public interface DogRepository extends JpaRepository<Dog, DogId>{
    
}
