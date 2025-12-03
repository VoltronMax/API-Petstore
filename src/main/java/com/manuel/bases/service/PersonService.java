package com.manuel.bases.service;

import java.util.List;

import com.manuel.bases.model.dto.PersonDto;

public interface PersonService {

    List<PersonDto> getAll();

    PersonDto create(PersonDto personDto);
    
}
