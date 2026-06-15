package com.example.hkt.controller;

import com.example.hkt.dto.BookDTO;
import com.example.hkt.entity.Book;
import com.example.hkt.service.BookService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Slf4j
@RequestMapping("/api/books")
@RequiredArgsConstructor
public class BookController {
    private final BookService bookService;

    @GetMapping
    public ResponseEntity<List<Book>> getAll(){return ResponseEntity.ok(bookService.getAll());}

    @GetMapping("/{id}")
    public ResponseEntity<Book> getById(@PathVariable Long id) {return ResponseEntity.ok(bookService.getById(id));}

    @PostMapping
    public ResponseEntity<Book> create(@Valid @RequestBody BookDTO bookDTO){
        Book saved = bookService.save(bookDTO, null);
        log.info("Create Book: {}", saved.getTitle());
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        bookService.delete(id);
        log.info("Delete Book By Id: {}"+ id);
        return ResponseEntity.noContent().build();
    }
}
