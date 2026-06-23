package com.hexaware.roadready.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.hexaware.roadready.entity.Review;

public interface ReviewRepository extends JpaRepository<Review, Long> {

}