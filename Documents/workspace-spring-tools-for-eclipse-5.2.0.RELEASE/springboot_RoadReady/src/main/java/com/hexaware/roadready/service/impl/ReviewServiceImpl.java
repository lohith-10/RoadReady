package com.hexaware.roadready.service.impl;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hexaware.roadready.dto.ReviewDTO;
import com.hexaware.roadready.entity.Car;
import com.hexaware.roadready.entity.Review;
import com.hexaware.roadready.entity.User;
import com.hexaware.roadready.repository.CarRepository;
import com.hexaware.roadready.repository.ReviewRepository;
import com.hexaware.roadready.repository.UserRepository;
import com.hexaware.roadready.service.ReviewService;

@Service
public class ReviewServiceImpl implements ReviewService {

    @Autowired
    private ReviewRepository reviewRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CarRepository carRepository;

    @Override
    public ReviewDTO addReview(ReviewDTO dto) {

        User user = userRepository.findById(dto.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Car car = carRepository.findById(dto.getCarId())
                .orElseThrow(() -> new RuntimeException("Car not found"));

        Review review = new Review();

        review.setRating(dto.getRating());
        review.setComments(dto.getComments());
        review.setReviewDate(LocalDate.now());

        review.setUser(user);
        review.setCar(car);

        Review savedReview = reviewRepository.save(review);

        ReviewDTO responseDto = new ReviewDTO();

        responseDto.setRating(savedReview.getRating());
        responseDto.setComments(savedReview.getComments());
        responseDto.setUserId(savedReview.getUser().getUserId());
        responseDto.setCarId(savedReview.getCar().getCarId());

        return responseDto;
    }

    @Override
    public ReviewDTO updateReview(Long reviewId, ReviewDTO dto) {

        Review review = reviewRepository.findById(reviewId)
                .orElseThrow(() -> new RuntimeException("Review not found"));

        User user = userRepository.findById(dto.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Car car = carRepository.findById(dto.getCarId())
                .orElseThrow(() -> new RuntimeException("Car not found"));

        review.setRating(dto.getRating());
        review.setComments(dto.getComments());
        review.setReviewDate(LocalDate.now());

        review.setUser(user);
        review.setCar(car);

        Review updatedReview = reviewRepository.save(review);

        ReviewDTO responseDto = new ReviewDTO();

        responseDto.setRating(updatedReview.getRating());
        responseDto.setComments(updatedReview.getComments());
        responseDto.setUserId(updatedReview.getUser().getUserId());
        responseDto.setCarId(updatedReview.getCar().getCarId());

        return responseDto;
    }

    @Override
    public ReviewDTO getReviewById(Long reviewId) {

        Review review = reviewRepository.findById(reviewId)
                .orElseThrow(() -> new RuntimeException("Review not found"));

        ReviewDTO dto = new ReviewDTO();

        dto.setRating(review.getRating());
        dto.setComments(review.getComments());

        if (review.getUser() != null) {
            dto.setUserId(review.getUser().getUserId());
        }

        if (review.getCar() != null) {
            dto.setCarId(review.getCar().getCarId());
        }

        return dto;
    }

    @Override
    public List<ReviewDTO> getAllReviews() {

        List<Review> reviews = reviewRepository.findAll();

        List<ReviewDTO> dtoList = new ArrayList<>();

        for (Review review : reviews) {

            ReviewDTO dto = new ReviewDTO();

            dto.setRating(review.getRating());
            dto.setComments(review.getComments());

            if (review.getUser() != null) {
                dto.setUserId(review.getUser().getUserId());
            }

            if (review.getCar() != null) {
                dto.setCarId(review.getCar().getCarId());
            }

            dtoList.add(dto);
        }

        return dtoList;
    }

    @Override
    public void deleteReview(Long reviewId) {

        reviewRepository.deleteById(reviewId);

    }

}