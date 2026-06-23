package com.hexaware.roadready.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.hexaware.roadready.entity.Contact;

public interface ContactRepository extends JpaRepository<Contact, Long> {

}