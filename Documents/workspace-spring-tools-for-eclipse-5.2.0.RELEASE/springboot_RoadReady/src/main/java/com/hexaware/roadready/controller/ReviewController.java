package com.hexaware.roadready.controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hexaware.roadready.dto.ReviewDTO;
import com.hexaware.roadready.service.ReviewService;

import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/reviews")
public class ReviewController {

    @Autowired
    private ReviewService reviewService;

    @PostMapping("/add")
    public ReviewDTO addReview(@RequestBody ReviewDTO dto) {

        return reviewService.addReview(dto);
    }

    @PutMapping("/update/{reviewId}")
    public ReviewDTO updateReview(@PathVariable Long reviewId,
                                  @RequestBody ReviewDTO dto) {

        return reviewService.updateReview(reviewId, dto);
    }

    @GetMapping("/{reviewId}")
    public ReviewDTO getReviewById(@PathVariable Long reviewId) {

        return reviewService.getReviewById(reviewId);
    }

    @GetMapping("/all")
    public List<ReviewDTO> getAllReviews() {

        return reviewService.getAllReviews();
    }

    @DeleteMapping("/delete/{reviewId}")
    public void deleteReview(@PathVariable Long reviewId) {

        reviewService.deleteReview(reviewId);
    }

}