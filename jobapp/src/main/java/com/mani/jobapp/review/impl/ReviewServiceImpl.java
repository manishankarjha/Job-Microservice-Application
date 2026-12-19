package com.mani.jobapp.review.impl;

import com.mani.jobapp.company.Company;
import com.mani.jobapp.company.CompanyService;
import com.mani.jobapp.review.Review;
import com.mani.jobapp.review.ReviewRepository;
import com.mani.jobapp.review.ReviewService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReviewServiceImpl implements ReviewService {

    private final ReviewRepository reviewRepository;
    private final CompanyService companyService;

    public ReviewServiceImpl(ReviewRepository reviewRepository, CompanyService companyService) {
        this.reviewRepository = reviewRepository;
        this.companyService = companyService;
    }

    @Override
    public List<Review> getAllReviews(Long companyId) {
        List<Review> reviews = reviewRepository.findByCompanyId(companyId);     //Spring itself finds the reviews for a given companyId
        return reviews;
    }

    @Override
    public Review getReviewById(Long companyId, Long reviewId) {
        List<Review> reviews = reviewRepository.findByCompanyId(companyId);
        return reviews.stream()
                .filter(review -> review.getId().equals(reviewId))
                .findFirst()
                .orElse(null);
    }

    @Override
    public boolean createReview(Long companyId, Review review) {
        Company company = companyService.getCompanyById(companyId);
        if(company != null){
            review.setCompany(company);
            reviewRepository.save(review);
            return true;
        }
        return false;
    }

    @Override
    public boolean updateReview(Long companyId, Long reviewId, Review updatedReview) {
        Company company = companyService.getCompanyById(companyId);    //if it doesn't have review with given Id, it will create one
        if(company != null){
            updatedReview.setId(reviewId);
            updatedReview.setCompany(company);
            reviewRepository.save(updatedReview);
            return true;
        }
        return false;
    }

    @Override
    public boolean deleteReview(Long companyId, Long reviewId) {
        Company company = companyService.getCompanyById(companyId);
        Review review = reviewRepository.findById(reviewId).orElse(null);
        if (company != null && review != null && review.getCompany().equals(company)){
            reviewRepository.delete(review);
            return true;
        }
        return false;
    }

//    public boolean deleteReview(Long companyId, Long reviewId){
//        Company company = companyService.getCompanyById(companyId);
//        if (company != null && reviewRepository.existsById(reviewId)) {
//            Review review = reviewRepository.findById(reviewId).orElse(null);
//            if(review != null && company.getReviews().contains(review)){     //check if the review belongs to that company or not
//                company.getReviews().remove(review);                         // Remove review from Company's collection
//                review.setCompany(null);                                     // Nullify the reference to company in review
//                reviewRepository.deleteById(reviewId);                       //Delete the review
//                return true;
//            }
//        }
//        return false;
//    }
}
