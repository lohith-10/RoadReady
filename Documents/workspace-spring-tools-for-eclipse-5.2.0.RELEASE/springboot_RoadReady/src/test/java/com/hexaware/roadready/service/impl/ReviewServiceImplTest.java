package com.hexaware.roadready.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.hexaware.roadready.dto.ReviewDTO;
import com.hexaware.roadready.service.ReviewService;

@SpringBootTest
class ReviewServiceImplTest {

    @Autowired
    private ReviewService reviewService;

    @Test
    void testAddReview() {

        ReviewDTO dto = new ReviewDTO();

        dto.setRating(5);
        dto.setComments("Excellent car and smooth ride");

        dto.setUserId(1L); // Existing user_id
        dto.setCarId(6L);  // Existing car_id

        ReviewDTO savedReview = reviewService.addReview(dto);

        assertNotNull(savedReview);
        assertEquals(5, savedReview.getRating());
        assertEquals("Excellent car and smooth ride", savedReview.getComments());
        assertEquals(1L, savedReview.getUserId());
        assertEquals(6L, savedReview.getCarId());
    }
}