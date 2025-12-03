package com.manuel.bases.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.manuel.bases.model.dto.PersonDto;
import com.manuel.bases.model.entity.Person;
import com.manuel.bases.repository.PersonRepository;

@Service
public class PersonServiceImpl implements PersonService{

    private final PersonRepository personRepository;

    public PersonServiceImpl(PersonRepository personRepository) {
        this.personRepository = personRepository;
    }
    
    @Override
    public List<PersonDto> getAll() {
        return personRepository.findAll().stream()
        .map(this::toDto)
        .toList();
    }

    @Override
    public PersonDto create(PersonDto personDto) {

        var entity = toEntity(personDto);

        var newEntity = personRepository.save(entity);

        var response = toDto(newEntity);

        return response;

    }

    private PersonDto toDto(Person person){
        var dto = new PersonDto();
        dto.setId(person.getId());
        dto.setName(person.getName());
        dto.setPhone(person.getPhone());
        dto.setEmail(person.getEmail());
        dto.setSalary(person.getSalary());
        return dto;
    }

    private Person toEntity(PersonDto personDto) {
        var entity = new Person();
        entity.setId(personDto.getId());
        entity.setName(personDto.getName());
        entity.setPhone(personDto.getPhone());
        entity.setEmail(personDto.getEmail());
        entity.setSalary(personDto.getSalary());
        return entity;
    }
    
}
