package com.bookstore.repository;

import com.bookstore.model.Book_23110331;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookRepository_23110331 extends JpaRepository<Book_23110331, Integer> {
    // có thể thêm custom query nếu cần, ví dụ:
    Book_23110331 findByTitle(String title);
}
