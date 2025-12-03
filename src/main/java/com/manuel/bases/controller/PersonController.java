package com.manuel.bases.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.manuel.bases.model.dto.PersonDto;
import com.manuel.bases.service.PersonService;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/api/people")
public class PersonController {

    private final PersonService personService;

    public PersonController(PersonService personService) {
        this.personService = personService;
    }



    @GetMapping
    public List<PersonDto> getAllPeople(@RequestParam String param) {
        return personService.getAll();
    }
    
    
}
