package com.hexaware.roadready.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hexaware.roadready.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

}