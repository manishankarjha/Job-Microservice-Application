package com.mani.reviewms.review.impl;


import com.mani.reviewms.review.Review;
import com.mani.reviewms.review.ReviewRepository;
import com.mani.reviewms.review.ReviewService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReviewServiceImpl implements ReviewService {

    private final ReviewRepository reviewRepository;

    public ReviewServiceImpl(ReviewRepository reviewRepository) {
        this.reviewRepository = reviewRepository;
    }

    @Override
    public List<Review> getAllReviews(Long companyId) {
        List<Review> reviews = reviewRepository.findByCompanyId(companyId);     //Spring itself finds the reviews for a given companyId
        return reviews;
    }

    @Override
    public Review getReviewById(Long reviewId) {
        return reviewRepository.findById(reviewId).orElse(null);
    }

    @Override
    public boolean createReview(Long companyId, Review review) {
        if(companyId != null && review != null){
            review.setCompanyId(companyId);
            reviewRepository.save(review);
            return true;
        }
        return false;
    }

    @Override
    public boolean updateReview(Long reviewId, Review updatedReview) {
        Review review = reviewRepository.findById(reviewId).orElse(null);
        if(review != null){
            updatedReview.setId(reviewId);         //Both of these two approaches will require companyId field in the request body,
            reviewRepository.save(updatedReview);  //otherwise after PUT request(without companyId in field in Request body),
            return true;                           //the previously added review will also get disappeared.
        }
        return false;
    }

//    @Override
//    public boolean updateReview(Long reviewId, Review updatedReview) {
//        Review review = reviewRepository.findById(reviewId).orElse(null);
//        if(review != null){
//            review.setTitle(updatedReview.getTitle());
//            review.setDescription(updatedReview.getDescription());
//            review.setRating(updatedReview.getRating());
//            review.setCompanyId(updatedReview.getCompanyId());
//            reviewRepository.save(review);
//            return true;
//        }
//        return false;
//    }

    @Override
    public boolean deleteReview(Long reviewId) {
        if (reviewRepository.existsById(reviewId)){
            reviewRepository.deleteById(reviewId);
            return true;
        }
        return false;
    }

}
