package com.hexaware.roadready.service;

import java.util.List;

import com.hexaware.roadready.dto.ReviewDTO;

public interface ReviewService {

    ReviewDTO addReview(ReviewDTO dto);

    ReviewDTO updateReview(Long reviewId, ReviewDTO dto);

    ReviewDTO getReviewById(Long reviewId);

    List<ReviewDTO> getAllReviews();

    void deleteReview(Long reviewId);

}