package com.bookstore.service.impl;

import com.bookstore.model.Rating_23110331;
import com.bookstore.repository.RatingRepository_23110331;
import com.bookstore.service.RatingService_23110331;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RatingServiceImpl_23110331 implements RatingService_23110331 {

    private final RatingRepository_23110331 ratingRepo;

    public RatingServiceImpl_23110331(RatingRepository_23110331 ratingRepo) {
        this.ratingRepo = ratingRepo;
    }

    @Override
    public List<Rating_23110331> getRatingsByBook(int bookId) {
        return ratingRepo.findByBook_Bookid(bookId);
    }

    @Override
    public Rating_23110331 saveRating(Rating_23110331 rating) {
        return ratingRepo.save(rating);
    }
}
