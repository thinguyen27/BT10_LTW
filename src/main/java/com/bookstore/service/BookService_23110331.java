package com.bookstore.service;

import com.bookstore.model.Book_23110331;
import java.util.List;

public interface BookService_23110331 {
    List<Book_23110331> getAllBooks();
    Book_23110331 getBookById(int id);
    Book_23110331 saveBook(Book_23110331 book);
    void deleteBook(int id);
}
