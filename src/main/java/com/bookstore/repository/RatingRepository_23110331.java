package com.bookstore.repository;

import com.bookstore.model.Rating_23110331;
import com.bookstore.model.RatingKey_23110331;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RatingRepository_23110331 extends JpaRepository<Rating_23110331, RatingKey_23110331> {
    // Lấy danh sách review theo bookId
    List<Rating_23110331> findByBook_Bookid(int bookid);

    // Lấy tất cả rating của 1 user
    List<Rating_23110331> findByUser_Id(int userId);
}
