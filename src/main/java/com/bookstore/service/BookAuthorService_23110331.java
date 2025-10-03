package com.bookstore.service;

import com.bookstore.model.BookAuthor_23110331;
import java.util.List;

public interface BookAuthorService_23110331 {
    List<BookAuthor_23110331> getAllBookAuthors();
    BookAuthor_23110331 saveBookAuthor(BookAuthor_23110331 ba);
    void deleteBookAuthor(int bookId, int authorId);
}
