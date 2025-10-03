package com.bookstore.service.impl;

import com.bookstore.model.BookAuthor_23110331;
import com.bookstore.model.BookAuthorKey_23110331;
import com.bookstore.repository.BookAuthorRepository_23110331;
import com.bookstore.service.BookAuthorService_23110331;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookAuthorServiceImpl_23110331 implements BookAuthorService_23110331 {

    private final BookAuthorRepository_23110331 bookAuthorRepo;

    public BookAuthorServiceImpl_23110331(BookAuthorRepository_23110331 bookAuthorRepo) {
        this.bookAuthorRepo = bookAuthorRepo;
    }

    @Override
    public List<BookAuthor_23110331> getAllBookAuthors() {
        return bookAuthorRepo.findAll();
    }

    @Override
    public BookAuthor_23110331 saveBookAuthor(BookAuthor_23110331 ba) {
        return bookAuthorRepo.save(ba);
    }

    @Override
    public void deleteBookAuthor(int bookId, int authorId) {
        bookAuthorRepo.deleteById(new BookAuthorKey_23110331(bookId, authorId));
    }
}
