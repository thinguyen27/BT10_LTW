package com.bookstore.model;

import java.io.Serializable;
import java.util.Objects;

public class BookAuthorKey_23110331 implements Serializable {
    private int book;
    private int author;

    // Constructor mặc định (bắt buộc cho JPA)
    public BookAuthorKey_23110331() {}

    // Constructor đầy đủ
    public BookAuthorKey_23110331(int book, int author) {
        this.book = book;
        this.author = author;
    }

    public int getBook() {
        return book;
    }

    public void setBook(int book) {
        this.book = book;
    }

    public int getAuthor() {
        return author;
    }

    public void setAuthor(int author) {
        this.author = author;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof BookAuthorKey_23110331)) return false;
        BookAuthorKey_23110331 that = (BookAuthorKey_23110331) o;
        return book == that.book && author == that.author;
    }

    @Override
    public int hashCode() {
        return Objects.hash(book, author);
    }
}
