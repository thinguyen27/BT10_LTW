package com.bookstore.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "book_author")
@Data
@NoArgsConstructor
@AllArgsConstructor
@IdClass(BookAuthorKey_23110331.class)
public class BookAuthor_23110331 {

    @Id
    @ManyToOne
    @JoinColumn(name = "bookid")
    private Book_23110331 book;

    @Id
    @ManyToOne
    @JoinColumn(name = "author_id")
    private Author_23110331 author;
}
