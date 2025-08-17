package br.com.italo.restwithspring.service;

import br.com.italo.restwithspring.controllers.BookController;
import br.com.italo.restwithspring.dto.BookDTO;
import br.com.italo.restwithspring.exception.ResourceNotFoundException;
import br.com.italo.restwithspring.mapper.BookMapper;
import br.com.italo.restwithspring.model.Book;
import br.com.italo.restwithspring.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

import static br.com.italo.restwithspring.mapper.ObjectMapper.parseListObjects;
import static br.com.italo.restwithspring.mapper.ObjectMapper.parseObject;
import static br.com.italo.restwithspring.utils.Consts.BOOK_NOT_FOUND_ID;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@Slf4j
@Service
@RequiredArgsConstructor
public class BookService {

    private final BookRepository repository;

    public BookDTO findById(Long id) {
        log.info("Finding book by id {}", id);
        var response = BookMapper.INSTANCE.toBookDTO(findBookOrThrow(id));
        addHateoasLinks(response);
        return response;
    }
    
    public List<BookDTO> findAll() {
        log.info("Finding all books");
        var books = parseListObjects(repository.findAll(), BookDTO.class);
        books.forEach(this::addHateoasLinks);
        return books;
    }
    
    public BookDTO create(BookDTO book) {
        log.info("Creating new book");
        var createdBook = BookMapper.INSTANCE.toBookDTO(repository.save(BookMapper.INSTANCE.toBook(book)));
        addHateoasLinks(createdBook);
        return createdBook;
    }
    
    public BookDTO update(BookDTO book) {
        log.info("Updating book with id {}", book.getId());
        Book existingBook = findBookOrThrow(book.getId());
        existingBook.setAuthor(book.getAuthor());
        existingBook.setTitle(book.getTitle());
        existingBook.setLaunchDate(book.getLaunchDate());
        existingBook.setPrice(book.getPrice());
        
        var updatedBook = BookMapper.INSTANCE.toBookDTO(repository.save(existingBook));
        addHateoasLinks(updatedBook);
        return updatedBook;
    }
    
    public void delete(Long id) {
        log.info("Deleting book with id {}", id);
        Book book = findBookOrThrow(id);
        repository.delete(book);
    }
    
    private Book findBookOrThrow(Long id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException(BOOK_NOT_FOUND_ID + id));
    }
    
    private void addHateoasLinks(BookDTO dto) {
        dto.add(linkTo(methodOn(BookController.class).findById(dto.getId())).withSelfRel().withType("GET"));
        dto.add(linkTo(methodOn(BookController.class).delete(dto.getId())).withRel("delete").withType("DELETE"));
        dto.add(linkTo(methodOn(BookController.class).findAll()).withRel("findAll").withType("GET"));
        dto.add(linkTo(methodOn(BookController.class).create(dto)).withRel("create").withType("POST"));
        dto.add(linkTo(methodOn(BookController.class).update(dto)).withRel("update").withType("PUT"));
    }
}
