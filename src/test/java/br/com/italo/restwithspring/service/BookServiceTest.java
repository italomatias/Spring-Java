package br.com.italo.restwithspring.service;

import br.com.italo.restwithspring.dto.BookDTO;
import br.com.italo.restwithspring.exception.ResourceNotFoundException;
import br.com.italo.restwithspring.mapper.BookMapper;
import br.com.italo.restwithspring.model.Book;
import br.com.italo.restwithspring.repository.BookRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@TestInstance(TestInstance.Lifecycle.PER_METHOD)
class BookServiceTest {

    private BookService service;

    @Mock
    private BookRepository repository;

    private Book book;
    private BookDTO bookDTO;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        service = new BookService(repository);

        // Mock data
        book = new Book();
        book.setId(1L);
        book.setAuthor("Author Test");
        book.setTitle("Title Test");
        book.setLaunchDate("2023-01-01");
        book.setPrice("29.99");

        bookDTO = new BookDTO();
        bookDTO.setId(1L);
        bookDTO.setAuthor("Author Test");
        bookDTO.setTitle("Title Test");
        bookDTO.setLaunchDate("2023-01-01");
        bookDTO.setPrice("29.99");
    }

    @Test
    void findById_WithExistingId_ReturnsBookDTO() {
        // Arrange
        when(repository.findById(1L)).thenReturn(Optional.of(book));

        // Act
        BookDTO result = service.findById(1L);

        // Assert
        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("Author Test", result.getAuthor());
        assertEquals("Title Test", result.getTitle());
        assertEquals("2023-01-01", result.getLaunchDate());
        assertEquals("29.99", result.getPrice());
        verify(repository, times(1)).findById(1L);
    }

    @Test
    void findById_WithNonExistingId_ThrowsResourceNotFoundException() {
        // Arrange
        when(repository.findById(99L)).thenReturn(Optional.empty());

        // Act & Assert
        ResourceNotFoundException exception = assertThrows(ResourceNotFoundException.class, () -> {
            service.findById(99L);
        });

        assertTrue(exception.getMessage().contains("Book not found for this id :99"));
        verify(repository, times(1)).findById(99L);
    }

    @Test
    void findAll_ReturnsListOfBookDTOs() {
        // Arrange
        List<Book> books = new ArrayList<>();
        books.add(book);

        Book book2 = new Book();
        book2.setId(2L);
        book2.setAuthor("Author Test 2");
        book2.setTitle("Title Test 2");
        book2.setLaunchDate("2023-02-02");
        book2.setPrice("39.99");
        books.add(book2);

        when(repository.findAll()).thenReturn(books);

        // Act
        List<BookDTO> result = service.findAll();

        // Assert
        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals(1L, result.get(0).getId());
        assertEquals(2L, result.get(1).getId());
        verify(repository, times(1)).findAll();
    }

    @Test
    void findAll_WithEmptyList_ReturnsEmptyList() {
        // Arrange
        when(repository.findAll()).thenReturn(new ArrayList<>());

        // Act
        List<BookDTO> result = service.findAll();

        // Assert
        assertNotNull(result);
        assertTrue(result.isEmpty());
        verify(repository, times(1)).findAll();
    }

    @Test
    void create_WithBookDTO_ReturnsCreatedBookDTO() {
        // Arrange
        when(repository.save(any(Book.class))).thenReturn(book);

        // Act
        BookDTO result = service.create(bookDTO);

        // Assert
        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("Author Test", result.getAuthor());
        assertEquals("Title Test", result.getTitle());
        assertEquals("2023-01-01", result.getLaunchDate());
        assertEquals("29.99", result.getPrice());
        verify(repository, times(1)).save(any(Book.class));
    }

    @Test
    void update_WithExistingBook_ReturnsUpdatedBookDTO() {
        // Arrange
        BookDTO updateDTO = new BookDTO();
        updateDTO.setId(1L);
        updateDTO.setAuthor("Updated Author");
        updateDTO.setTitle("Updated Title");
        updateDTO.setLaunchDate("2023-03-03");
        updateDTO.setPrice("49.99");

        Book updatedBook = new Book();
        updatedBook.setId(1L);
        updatedBook.setAuthor("Updated Author");
        updatedBook.setTitle("Updated Title");
        updatedBook.setLaunchDate("2023-03-03");
        updatedBook.setPrice("49.99");

        when(repository.findById(1L)).thenReturn(Optional.of(book));
        when(repository.save(any(Book.class))).thenReturn(updatedBook);

        // Act
        BookDTO result = service.update(updateDTO);

        // Assert
        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("Updated Author", result.getAuthor());
        assertEquals("Updated Title", result.getTitle());
        assertEquals("2023-03-03", result.getLaunchDate());
        assertEquals("49.99", result.getPrice());
        verify(repository, times(1)).findById(1L);
        verify(repository, times(1)).save(any(Book.class));
    }

    @Test
    void update_WithNonExistingBook_ThrowsResourceNotFoundException() {
        // Arrange
        BookDTO updateDTO = new BookDTO();
        updateDTO.setId(99L);
        updateDTO.setAuthor("Updated Author");
        updateDTO.setTitle("Updated Title");
        updateDTO.setLaunchDate("2023-03-03");
        updateDTO.setPrice("49.99");

        when(repository.findById(99L)).thenReturn(Optional.empty());

        // Act & Assert
        ResourceNotFoundException exception = assertThrows(ResourceNotFoundException.class, () -> {
            service.update(updateDTO);
        });

        assertTrue(exception.getMessage().contains("Book not found for this id :99"));
        verify(repository, times(1)).findById(99L);
        verify(repository, never()).save(any(Book.class));
    }

    @Test
    void delete_WithExistingId_DeletesBook() {
        // Arrange
        when(repository.findById(1L)).thenReturn(Optional.of(book));
        doNothing().when(repository).delete(book);

        // Act
        service.delete(1L);

        // Assert
        verify(repository, times(1)).findById(1L);
        verify(repository, times(1)).delete(book);
    }

    @Test
    void delete_WithNonExistingId_ThrowsResourceNotFoundException() {
        // Arrange
        when(repository.findById(99L)).thenReturn(Optional.empty());

        // Act & Assert
        ResourceNotFoundException exception = assertThrows(ResourceNotFoundException.class, () -> {
            service.delete(99L);
        });

        assertTrue(exception.getMessage().contains("Book not found for this id :99"));
        verify(repository, times(1)).findById(99L);
        verify(repository, never()).delete(any(Book.class));
    }
}