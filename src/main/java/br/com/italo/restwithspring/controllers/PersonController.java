package br.com.italo.restwithspring.controllers;

import br.com.italo.restwithspring.controllers.interfaces.PersonControllerInterface;
import br.com.italo.restwithspring.dto.PersonDTO;
import br.com.italo.restwithspring.dto.PersonDTOV2;
import br.com.italo.restwithspring.service.PersonService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/persons")
@Tag(name = "Person API", description = "Endpoints for Managing Persons")
@AllArgsConstructor
public class PersonController implements PersonControllerInterface {

    private PersonService service;

    @Override
    public PersonDTO findById(@PathVariable("id") Long id) {
        return service.findById(id);
    }

    @Override
    public List<PersonDTO> findAll() {return service.findAll();}

    @Override
    public PersonDTO create(@RequestBody PersonDTO person) {
        return service.create(person);
    }

    @Override
    public PersonDTOV2 create(@RequestBody PersonDTOV2 person) {
        return service.create(person);
    }

    @Override
    public PersonDTO update(@RequestBody PersonDTO person) {
        return service.update(person);
    }

    @Override
    public ResponseEntity<?> delete(@PathVariable("id") Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
