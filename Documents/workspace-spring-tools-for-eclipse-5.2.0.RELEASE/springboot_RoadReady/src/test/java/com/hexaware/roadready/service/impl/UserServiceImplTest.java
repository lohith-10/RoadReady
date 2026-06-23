package com.hexaware.roadready.service.impl;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.hexaware.roadready.dto.UserDTO;
import com.hexaware.roadready.service.UserService;

@SpringBootTest
class UserServiceImplTest {

    @Autowired
    private UserService userService;

    @Test
    void testAddUser() {

    	UserDTO dto = new UserDTO();

    	dto.setFirstName("Ram");
    	dto.setLastName("S");
    	dto.setEmail("Ram@gmail.com");
    	dto.setPassword("pass123");
    	dto.setPhoneNumber("9876543216");
    	dto.setRole("CUSTOMER");

    	UserDTO savedUser = userService.addUser(dto);

    	assertNotNull(savedUser);
}
}