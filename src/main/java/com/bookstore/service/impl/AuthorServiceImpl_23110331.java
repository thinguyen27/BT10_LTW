package com.bookstore.service.impl;

import com.bookstore.model.Author_23110331;
import com.bookstore.repository.AuthorRepository_23110331;
import com.bookstore.service.AuthorService_23110331;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AuthorServiceImpl_23110331 implements AuthorService_23110331 {

    private final AuthorRepository_23110331 authorRepo;

    public AuthorServiceImpl_23110331(AuthorRepository_23110331 authorRepo) {
        this.authorRepo = authorRepo;
    }

    @Override
    public List<Author_23110331> getAllAuthors() {
        return authorRepo.findAll();
    }

    @Override
    public Author_23110331 getAuthorById(int id) {
        return authorRepo.findById(id).orElse(null);
    }

    @Override
    public Author_23110331 saveAuthor(Author_23110331 author) {
        return authorRepo.save(author);
    }

    @Override
    public void deleteAuthor(int id) {
        authorRepo.deleteById(id);
    }
}
