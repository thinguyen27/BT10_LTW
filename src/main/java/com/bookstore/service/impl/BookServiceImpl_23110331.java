package com.bookstore.service.impl;

import com.bookstore.model.Book_23110331;
import com.bookstore.repository.BookRepository_23110331;
import com.bookstore.service.BookService_23110331;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookServiceImpl_23110331 implements BookService_23110331 {

    private final BookRepository_23110331 bookRepo;

    // Constructor injection
    public BookServiceImpl_23110331(BookRepository_23110331 bookRepo) {
        this.bookRepo = bookRepo;
    }

    @Override
    public List<Book_23110331> getAllBooks() {
        return bookRepo.findAll();
    }

    @Override
    public Book_23110331 getBookById(int id) {
        return bookRepo.findById(id).orElse(null);
    }

    @Override
    public Book_23110331 saveBook(Book_23110331 book) {
        return bookRepo.save(book);
    }

    @Override
    public void deleteBook(int id) {
        bookRepo.deleteById(id);
    }
}
