package br.com.italo.restwithspring.controllers;

import br.com.italo.restwithspring.controllers.interfaces.BookControllerInterface;
import br.com.italo.restwithspring.dto.BookDTO;
import br.com.italo.restwithspring.service.BookService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
@Tag(name = "Book API", description = "Endpoints for Managing Books")
@AllArgsConstructor
public class BookController implements BookControllerInterface {

    private BookService service;

    @Override
    public BookDTO findById(@PathVariable("id") Long id) {
        return service.findById(id);
    }

    @Override
    public List<BookDTO> findAll() {
        return service.findAll();
    }

    @Override
    public BookDTO create(@RequestBody BookDTO book) {
        return service.create(book);
    }

    @Override
    public BookDTO update(@RequestBody BookDTO book) {
        return service.update(book);
    }

    @Override
    public ResponseEntity<?> delete(@PathVariable("id") Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
