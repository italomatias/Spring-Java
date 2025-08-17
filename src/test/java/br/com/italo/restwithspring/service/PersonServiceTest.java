package br.com.italo.restwithspring.service;

import br.com.italo.restwithspring.dto.PersonDTO;
import br.com.italo.restwithspring.dto.PersonDTOV2;
import br.com.italo.restwithspring.exception.ResourceNotFoundException;
import br.com.italo.restwithspring.model.Person;
import br.com.italo.restwithspring.repository.PersonRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class PersonServiceTest {
    
    private static final Long ID = 1L;
    private static final String FIRST_NAME = "John";
    private static final String LAST_NAME = "Doe";
    private static final String ADDRESS = "Some address";
    private static final String GENDER = "Male";
    private static final String PHONE_NUMBER = "1234567890";
    
    @Mock
    private PersonRepository repository;
    
    private PersonService service;
    
    private Person person;
    private PersonDTO personDTO;
    private PersonDTOV2 personDTOV2;
    
    @BeforeEach
    void setUp() {
        // Initialize mocks
        MockitoAnnotations.openMocks(this);
        
        // Create the service with the mocked repository
        service = new PersonService(repository);
        
        // Create test data
        person = new Person();
        person.setId(ID);
        person.setFirstName(FIRST_NAME);
        person.setLastName(LAST_NAME);
        person.setAddress(ADDRESS);
        person.setGender(GENDER);
        
        personDTO = new PersonDTO();
        personDTO.setId(ID);
        personDTO.setFirstName(FIRST_NAME);
        personDTO.setLastName(LAST_NAME);
        personDTO.setAddress(ADDRESS);
        personDTO.setGender(GENDER);
        
        personDTOV2 = new PersonDTOV2();
        personDTOV2.setId(ID);
        personDTOV2.setFirstName(FIRST_NAME);
        personDTOV2.setLastName(LAST_NAME);
        personDTOV2.setAddress(ADDRESS);
        personDTOV2.setGender(GENDER);
        personDTOV2.setPhoneNumber(PHONE_NUMBER);
        personDTOV2.setBirthDay(new Date());
    }

    @Test
    void findById_WithExistingId_ReturnsPersonDTO() {
        // Arrange
        // Mock the repository to return our test person
        when(repository.findById(ID)).thenReturn(Optional.of(person));
        
        // Act
        PersonDTO result = service.findById(ID);
        
        // Assert
        assertNotNull(result);
        assertEquals(ID, result.getId());
        assertEquals(FIRST_NAME, result.getFirstName());
        assertEquals(LAST_NAME, result.getLastName());
        assertEquals(ADDRESS, result.getAddress());
        assertEquals(GENDER, result.getGender());
        
        // Verify repository was called
        verify(repository, times(1)).findById(ID);
    }
    
    @Test
    void findById_WithNonExistingId_ThrowsResourceNotFoundException() {
        // Arrange
        Long nonExistingId = 999L;
        when(repository.findById(nonExistingId)).thenReturn(Optional.empty());
        
        // Act & Assert
        ResourceNotFoundException exception = assertThrows(ResourceNotFoundException.class, 
            () -> service.findById(nonExistingId));
        
        assertTrue(exception.getMessage().contains(nonExistingId.toString()));
        
        // Verify repository was called
        verify(repository, times(1)).findById(nonExistingId);
    }

    @Test
    void findAll_ReturnsListOfPersonDTOs() {
        // Arrange
        // Create a list with our test person
        List<Person> persons = new ArrayList<>();
        persons.add(person);
        
        // Mock the repository to return our test list
        when(repository.findAll()).thenReturn(persons);
        
        // Act
        List<PersonDTO> result = service.findAll();
        
        // Assert
        assertNotNull(result);
        assertEquals(1, result.size());
        
        PersonDTO dto = result.get(0);
        assertEquals(ID, dto.getId());
        assertEquals(FIRST_NAME, dto.getFirstName());
        assertEquals(LAST_NAME, dto.getLastName());
        assertEquals(ADDRESS, dto.getAddress());
        assertEquals(GENDER, dto.getGender());
        
        // Verify repository was called
        verify(repository, times(1)).findAll();
    }
    
    @Test
    void findAll_WithEmptyList_ReturnsEmptyList() {
        // Arrange
        // Mock the repository to return an empty list
        when(repository.findAll()).thenReturn(new ArrayList<>());
        
        // Act
        List<PersonDTO> result = service.findAll();
        
        // Assert
        assertNotNull(result);
        assertTrue(result.isEmpty());
        
        // Verify repository was called
        verify(repository, times(1)).findAll();
    }

    @Test
    void create_WithPersonDTO_ReturnsCreatedPersonDTO() {
        // Arrange
        // Create a DTO with test data (no ID yet, as it would be assigned by the database)
        PersonDTO inputDTO = new PersonDTO();
        inputDTO.setFirstName(FIRST_NAME);
        inputDTO.setLastName(LAST_NAME);
        inputDTO.setAddress(ADDRESS);
        inputDTO.setGender(GENDER);
        
        // Create a Person that would be returned after saving
        Person savedPerson = new Person();
        savedPerson.setId(ID); // This would be assigned by the database
        savedPerson.setFirstName(FIRST_NAME);
        savedPerson.setLastName(LAST_NAME);
        savedPerson.setAddress(ADDRESS);
        savedPerson.setGender(GENDER);
        
        // Mock the repository to return our saved person
        when(repository.save(any(Person.class))).thenReturn(savedPerson);
        
        // Act
        PersonDTO result = service.create(inputDTO);
        
        // Assert
        assertNotNull(result);
        assertEquals(ID, result.getId());
        assertEquals(FIRST_NAME, result.getFirstName());
        assertEquals(LAST_NAME, result.getLastName());
        assertEquals(ADDRESS, result.getAddress());
        assertEquals(GENDER, result.getGender());
        
        // Verify repository was called
        verify(repository, times(1)).save(any(Person.class));
    }

    @Test
    void testCreate_WithPersonDTOV2_VerifyRepositoryInteraction() {
        // This test focuses only on verifying that the repository is called
        // We can't easily test the full functionality due to the static PersonV2Mapper.INSTANCE
        
        // Arrange
        // Mock the repository to return a person when save is called
        when(repository.save(any(Person.class))).thenReturn(person);
        
        // Act
        service.create(personDTOV2);
        
        // Assert
        // Verify repository was called
        verify(repository, times(1)).save(any(Person.class));
    }

    @Test
    void update_WithExistingPerson_ReturnsUpdatedPersonDTO() {
        // Arrange
        // Create a DTO with updated values
        PersonDTO inputDTO = new PersonDTO();
        inputDTO.setId(ID);
        inputDTO.setFirstName("Updated First Name");
        inputDTO.setLastName("Updated Last Name");
        inputDTO.setAddress("Updated Address");
        inputDTO.setGender("Female");
        
        // Create an existing person that would be found in the database
        Person existingPerson = new Person();
        existingPerson.setId(ID);
        existingPerson.setFirstName(FIRST_NAME);
        existingPerson.setLastName(LAST_NAME);
        existingPerson.setAddress(ADDRESS);
        existingPerson.setGender(GENDER);
        
        // Create an updated person that would be saved to the database
        Person updatedPerson = new Person();
        updatedPerson.setId(ID);
        updatedPerson.setFirstName("Updated First Name");
        updatedPerson.setLastName("Updated Last Name");
        updatedPerson.setAddress("Updated Address");
        updatedPerson.setGender("Female");
        
        // Mock the repository methods
        when(repository.findById(ID)).thenReturn(Optional.of(existingPerson));
        when(repository.save(any(Person.class))).thenReturn(updatedPerson);
        
        // Act
        PersonDTO result = service.update(inputDTO);
        
        // Assert
        assertNotNull(result);
        assertEquals(ID, result.getId());
        assertEquals("Updated First Name", result.getFirstName());
        assertEquals("Updated Last Name", result.getLastName());
        assertEquals("Updated Address", result.getAddress());
        assertEquals("Female", result.getGender());
        
        // Verify repository was called
        verify(repository, times(1)).findById(ID);
        verify(repository, times(1)).save(any(Person.class));
    }
    
    @Test
    void update_WithNonExistingPerson_ThrowsResourceNotFoundException() {
        // Arrange
        // Create a DTO with a non-existing ID
        Long nonExistingId = 999L;
        PersonDTO inputDTO = new PersonDTO();
        inputDTO.setId(nonExistingId);
        inputDTO.setFirstName("Updated First Name");
        inputDTO.setLastName("Updated Last Name");
        inputDTO.setAddress("Updated Address");
        inputDTO.setGender("Female");
        
        // Mock the repository to return empty when findById is called with the non-existing ID
        when(repository.findById(nonExistingId)).thenReturn(Optional.empty());
        
        // Act & Assert
        ResourceNotFoundException exception = assertThrows(ResourceNotFoundException.class, 
            () -> service.update(inputDTO));
        
        assertTrue(exception.getMessage().contains(nonExistingId.toString()));
        
        // Verify repository was called
        verify(repository, times(1)).findById(nonExistingId);
        verify(repository, never()).save(any(Person.class));
    }

    @Test
    void delete_WithExistingId_DeletesPerson() {
        // Arrange
        // Create a person that would be found in the database
        Person existingPerson = new Person();
        existingPerson.setId(ID);
        existingPerson.setFirstName(FIRST_NAME);
        existingPerson.setLastName(LAST_NAME);
        existingPerson.setAddress(ADDRESS);
        existingPerson.setGender(GENDER);
        
        // Mock the repository to return our person when findById is called
        when(repository.findById(ID)).thenReturn(Optional.of(existingPerson));
        
        // Act
        service.delete(ID);
        
        // Assert
        // Verify repository methods were called
        verify(repository, times(1)).findById(ID);
        verify(repository, times(1)).delete(existingPerson);
    }
    
    @Test
    void delete_WithNonExistingId_ThrowsResourceNotFoundException() {
        // Arrange
        // Define a non-existing ID
        Long nonExistingId = 999L;
        
        // Mock the repository to return empty when findById is called with the non-existing ID
        when(repository.findById(nonExistingId)).thenReturn(Optional.empty());
        
        // Act & Assert
        ResourceNotFoundException exception = assertThrows(ResourceNotFoundException.class, 
            () -> service.delete(nonExistingId));
        
        assertTrue(exception.getMessage().contains(nonExistingId.toString()));
        
        // Verify repository methods were called
        verify(repository, times(1)).findById(nonExistingId);
        verify(repository, never()).delete(any(Person.class));
    }
}