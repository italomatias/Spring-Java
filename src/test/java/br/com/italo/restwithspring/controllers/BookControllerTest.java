package br.com.italo.restwithspring.controllers;

import br.com.italo.restwithspring.dto.BookDTO;
import br.com.italo.restwithspring.service.BookService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@TestInstance(TestInstance.Lifecycle.PER_METHOD)
@ExtendWith(MockitoExtension.class)
class BookControllerTest {

    @InjectMocks
    private BookController controller;

    @Mock
    private BookService service;

    private BookDTO bookDTO;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        bookDTO = new BookDTO();
        bookDTO.setId(1L);
        bookDTO.setAuthor("Author Test");
        bookDTO.setTitle("Title Test");
        bookDTO.setLaunchDate("2023-01-01");
        bookDTO.setPrice("29.99");
    }

    @Test
    void findById_ReturnsBookDTO() {
        // Arrange
        when(service.findById(1L)).thenReturn(bookDTO);

        // Act
        BookDTO result = controller.findById(1L);

        // Assert
        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("Author Test", result.getAuthor());
        assertEquals("Title Test", result.getTitle());
        assertEquals("2023-01-01", result.getLaunchDate());
        assertEquals("29.99", result.getPrice());
        verify(service, times(1)).findById(1L);
    }

    @Test
    void findAll_ReturnsListOfBookDTOs() {
        // Arrange
        List<BookDTO> books = new ArrayList<>();
        books.add(bookDTO);

        BookDTO bookDTO2 = new BookDTO();
        bookDTO2.setId(2L);
        bookDTO2.setAuthor("Author Test 2");
        bookDTO2.setTitle("Title Test 2");
        bookDTO2.setLaunchDate("2023-02-02");
        bookDTO2.setPrice("39.99");
        books.add(bookDTO2);

        when(service.findAll()).thenReturn(books);

        // Act
        List<BookDTO> result = controller.findAll();

        // Assert
        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals(1L, result.get(0).getId());
        assertEquals(2L, result.get(1).getId());
        verify(service, times(1)).findAll();
    }

    @Test
    void create_ReturnsCreatedBookDTO() {
        // Arrange
        when(service.create(any(BookDTO.class))).thenReturn(bookDTO);

        // Act
        BookDTO result = controller.create(bookDTO);

        // Assert
        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("Author Test", result.getAuthor());
        assertEquals("Title Test", result.getTitle());
        assertEquals("2023-01-01", result.getLaunchDate());
        assertEquals("29.99", result.getPrice());
        verify(service, times(1)).create(any(BookDTO.class));
    }

    @Test
    void update_ReturnsUpdatedBookDTO() {
        // Arrange
        BookDTO updateDTO = new BookDTO();
        updateDTO.setId(1L);
        updateDTO.setAuthor("Updated Author");
        updateDTO.setTitle("Updated Title");
        updateDTO.setLaunchDate("2023-03-03");
        updateDTO.setPrice("49.99");

        when(service.update(any(BookDTO.class))).thenReturn(updateDTO);

        // Act
        BookDTO result = controller.update(updateDTO);

        // Assert
        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("Updated Author", result.getAuthor());
        assertEquals("Updated Title", result.getTitle());
        assertEquals("2023-03-03", result.getLaunchDate());
        assertEquals("49.99", result.getPrice());
        verify(service, times(1)).update(any(BookDTO.class));
    }

    @Test
    void delete_ReturnsNoContent() {
        // Arrange
        doNothing().when(service).delete(1L);

        // Act
        ResponseEntity<?> response = controller.delete(1L);

        // Assert
        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
        assertNull(response.getBody());
        verify(service, times(1)).delete(1L);
    }
}