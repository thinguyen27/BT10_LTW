package com.bookstore.model;

import jakarta.persistence.*;
import lombok.*;

import java.sql.Date;
import java.util.List;

@Entity
@Table(name = "books")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Book_23110331 {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int bookid;

    private Integer isbn;

    @Column(length = 200, nullable = false)
    private String title;

    @Column(length = 100)
    private String publisher;

    private Double price;

    @Column(columnDefinition = "TEXT")
    private String description;

    private Date publish_date;

    private String cover_image;

    private Integer quantity;

    // Quan hệ với Rating
    @OneToMany(mappedBy = "book", cascade = CascadeType.ALL)
    private List<Rating_23110331> ratings;

    // Quan hệ với Author (qua bảng book_author)
    @OneToMany(mappedBy = "book", cascade = CascadeType.ALL)
    private List<BookAuthor_23110331> bookAuthors;
}
