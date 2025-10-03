package com.bookstore.model;

import jakarta.persistence.*;
import lombok.*;

import java.sql.Date;
import java.util.List;

@Entity
@Table(name = "author")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Author_23110331 {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int author_id;

    @Column(nullable = false, length = 100)
    private String author_name;

    private Date date_of_birth;

    // Quan hệ với Book (qua bảng book_author)
    @OneToMany(mappedBy = "author", cascade = CascadeType.ALL)
    private List<BookAuthor_23110331> bookAuthors;
}
