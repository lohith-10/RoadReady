package com.hexaware.roadready.service;

import java.util.List;

import com.hexaware.roadready.dto.UserDTO;
import com.hexaware.roadready.entity.User;

public interface UserService {

    UserDTO addUser(UserDTO dto);

    UserDTO updateUser(Long userId, UserDTO dto);

    UserDTO getUserById(Long userId);

    List<UserDTO> getAllUsers();

    void deleteUser(Long userId);

}