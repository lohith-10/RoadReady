package com.hexaware.roadready.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hexaware.roadready.dto.UserDTO;
import com.hexaware.roadready.service.UserService;

import jakarta.validation.Valid;


@RestController
@RequestMapping("/users")
public class UserController {
	
	@Autowired
	private UserService userService;
	
	@PostMapping("/add")
	public UserDTO addUser(@Valid @RequestBody UserDTO dto) {
	    return userService.addUser(dto);
	}

	@PutMapping("/update/{userId}")
	public UserDTO updateUser(@PathVariable Long userId,
	                          @RequestBody UserDTO dto) {
	    return userService.updateUser(userId, dto);
	}

	@GetMapping("/{userId}")
	public UserDTO getUserById(@PathVariable Long userId) {
	    return userService.getUserById(userId);
	}

	@GetMapping("/all")
	public List<UserDTO> getAllUsers() {
	    return userService.getAllUsers();
	}

	@DeleteMapping("/delete/{userId}")
	public void deleteUser(@PathVariable Long userId) {
	    userService.deleteUser(userId);
	}

}
