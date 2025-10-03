package com.bookstore.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.Date;
import java.util.List;

@Entity
@Table(name = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User_23110331 {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = false, length = 50, unique = true)
    private String email;

    @Column(nullable = false, length = 50)
    private String fullname;

    private Integer phone;

    @Column(nullable = false, length = 32)
    private String passwd;

    @Temporal(TemporalType.TIMESTAMP)
    private Date signup_date;

    @Temporal(TemporalType.TIMESTAMP)
    private Date last_login;

    private Boolean is_admin;

    // Quan hệ với Rating
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    private List<Rating_23110331> ratings;
}
