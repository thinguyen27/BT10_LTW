package com.bookstore.service;

import com.bookstore.model.Rating_23110331;
import java.util.List;

public interface RatingService_23110331 {
    List<Rating_23110331> getRatingsByBook(int bookId);
    Rating_23110331 saveRating(Rating_23110331 rating);
}
