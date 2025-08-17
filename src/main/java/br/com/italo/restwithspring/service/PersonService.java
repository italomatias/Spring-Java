package br.com.italo.restwithspring.service;

import br.com.italo.restwithspring.controllers.PersonController;
import br.com.italo.restwithspring.dto.PersonDTOV2;
import br.com.italo.restwithspring.exception.ResourceNotFoundException;

import static br.com.italo.restwithspring.mapper.ObjectMapper.parseObject;
import static br.com.italo.restwithspring.mapper.ObjectMapper.parseListObjects;

import br.com.italo.restwithspring.mapper.PersonV2Mapper;
import br.com.italo.restwithspring.model.Person;
import br.com.italo.restwithspring.repository.PersonRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import br.com.italo.restwithspring.dto.PersonDTO;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;

import java.util.List;

import static br.com.italo.restwithspring.utils.Consts.PERSON_NOT_FOUND_ID;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@Slf4j
@Service
@RequiredArgsConstructor
public class PersonService {
    private final PersonRepository repository;

    public PersonDTO findById(Long id) {
        log.info("Finding person by id {}", id);
        var response = (parseObject(findPersonOrThrow(id), PersonDTO.class));
        addHateoasLinks(response);
        return response;
    }

    public List<PersonDTO> findAll() {
        log.info("Finding all people");
        var persons = parseListObjects(repository.findAll(), PersonDTO.class);
        persons.forEach(this::addHateoasLinks);
        return persons;
    }

    public PersonDTO create(PersonDTO person) {
        log.info("Creating new person");
        var createdPerson = parseObject(repository.save(parseObject(person, Person.class)), PersonDTO.class);
        addHateoasLinks(createdPerson);
        return createdPerson;
    }

    public PersonDTOV2 create(PersonDTOV2 person) {
        log.info("Creating new person V2");
        return PersonV2Mapper.INSTANCE.toPersonDTOV2(repository.save(PersonV2Mapper.INSTANCE.toPerson(person)));
    }

    public PersonDTO update(PersonDTO person) {
        log.info("Updating person with id {}", person.getId());
        Person existingPerson = findPersonOrThrow(person.getId());
        existingPerson.setFirstName(person.getFirstName());
        existingPerson.setLastName(person.getLastName());
        existingPerson.setAddress(person.getAddress());
        existingPerson.setGender(person.getGender());

        var updatedPerson = parseObject(repository.save(existingPerson), PersonDTO.class);
        addHateoasLinks(updatedPerson);
        return updatedPerson;
    }

    public void delete(Long id) {
        log.info("Deleting person with id {}", id);
        Person person = findPersonOrThrow(id);
        repository.delete(person);
    }

    private Person findPersonOrThrow(Long id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException(PERSON_NOT_FOUND_ID + id));
    }

    private void addHateoasLinks(PersonDTO dto) {
        dto.add(linkTo(methodOn(PersonController.class).findById(dto.getId())).withSelfRel().withType("GET"));
        dto.add(linkTo(methodOn(PersonController.class).delete(dto.getId())).withRel("delete").withType("DELETE"));
        dto.add(linkTo(methodOn(PersonController.class).findAll()).withRel("findAll").withType("GET"));
        dto.add(linkTo(methodOn(PersonController.class).create(dto)).withRel("create").withType("POST"));
        dto.add(linkTo(methodOn(PersonController.class).update(dto)).withRel("update").withType("PUT"));
    }
}