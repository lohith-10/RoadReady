package com.hexaware.roadready.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.hexaware.roadready.entity.Brand;

public interface BrandRepository extends JpaRepository<Brand, Long> {

}