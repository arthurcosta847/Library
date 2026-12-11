package com.example.library.service;

import com.example.library.dto.BookRequest;
import com.example.library.dto.BookResponse;
import com.example.library.model.Book;
import com.example.library.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BookService {

    private final BookRepository repository;

    public BookService(BookRepository repository) {
        this.repository = repository;
    }

    public List<BookResponse> findAll() {
        List<Book> books = repository.findAll();
        List<BookResponse> responses = new ArrayList<>();

        for (Book book : books){
            responses.add(toResponse(book));
        }
        return responses;
    }

    public BookResponse findById(Long id) {
        Book book = repository.findById(id).orElse(null);
        if (book == null){
            return null;
        }
        return toResponse(book);
    }

    public BookResponse create(BookRequest request) {
        Book book = new Book();
        book.setTitle(request.title());
        book.setIsbn(request.isbn());
        book.setPublicationYear(request.publicationYear());

        if(request.available() == null){
            book.setAvailable(true);
        } else {
            book.setAvailable(request.available());
        }

        Book saved = repository.save(book);
        return toResponse(saved);
    }

    public BookResponse update(long id, BookRequest request) {
        Book existing = repository.findById(id).orElse(null);

        if (existing == null) {
            return null;
        }

        existing.setIsbn(request.isbn());
        existing.setTitle(request.title());
        existing.setPublicationYear(request.publicationYear());

        if (request.available() != null){
            existing.setAvailable(request.available());
        }

        Book saved = repository.save(existing);
        return toResponse(saved);
    }

    public boolean delete(Long id) {
        if (!repository.existsById(id)) {
            return false;
        }
        repository.deleteById(id);
        return true;
    }

    private BookResponse toResponse(Book book){
        return new BookResponse(book.getId(), book.getTitle(), book.getIsbn(), book.getPublicationYear(), book.isAvailable());
    }
}
