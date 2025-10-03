package com.bookstore.service;

import com.bookstore.model.Author_23110331;
import java.util.List;

public interface AuthorService_23110331 {
    List<Author_23110331> getAllAuthors();
    Author_23110331 getAuthorById(int id);
    Author_23110331 saveAuthor(Author_23110331 author);
    void deleteAuthor(int id);
}
