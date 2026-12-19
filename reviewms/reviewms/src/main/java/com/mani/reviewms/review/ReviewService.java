package com.mani.reviewms.review;

import java.util.List;

public interface ReviewService {

    List<Review> getAllReviews(Long companyId);
    Review getReviewById(Long reviewId);
    boolean createReview(Long companyId, Review review);
    boolean updateReview(Long reviewId, Review updatedReview);
    boolean deleteReview(Long reviewId);
}
