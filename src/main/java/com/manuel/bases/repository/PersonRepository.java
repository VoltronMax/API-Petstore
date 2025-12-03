package com.manuel.bases.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.manuel.bases.model.entity.Person;

public interface PersonRepository extends JpaRepository<Person, Long>{
    
}
