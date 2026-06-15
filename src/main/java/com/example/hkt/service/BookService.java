package com.example.hkt.service;

import com.example.hkt.dto.BookDTO;
import com.example.hkt.entity.Book;
import com.example.hkt.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookService {
    private final BookRepository repo;

    public List<Book> getAll() {return repo.findAll();}

    public Book getById (Long id) {return repo.findById(id).orElseThrow(()-> new IllegalArgumentException("Book not found with id: " + id));}

    public Book save(BookDTO bookDTO, Long id){
        if (id != null && !repo.existsById(id)){
            throw  new IllegalArgumentException("Book not found with id : " + id);
        }
        return repo.save(Book.builder().id(id).title(bookDTO.getTitle()).author(bookDTO.getAuthor()).price(bookDTO.getPrice()).price(bookDTO.getPrice()).build());
    }

    public void delete (Long id){
        if(!repo.existsById(id)){
            throw new IllegalArgumentException("Book not found with id: " + id);
        }
        repo.deleteById(id);
    }
}
