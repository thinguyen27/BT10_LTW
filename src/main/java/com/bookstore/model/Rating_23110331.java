package com.bookstore.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "rating")
@Data
@NoArgsConstructor
@AllArgsConstructor
@IdClass(RatingKey_23110331.class) // Composite Key
public class Rating_23110331 {

    @Id
    @ManyToOne
    @JoinColumn(name = "userid")
    private User_23110331 user;

    @Id
    @ManyToOne
    @JoinColumn(name = "bookid")
    private Book_23110331 book;

    private Byte rating;

    @Column(columnDefinition = "TEXT")
    private String review_text;
}
