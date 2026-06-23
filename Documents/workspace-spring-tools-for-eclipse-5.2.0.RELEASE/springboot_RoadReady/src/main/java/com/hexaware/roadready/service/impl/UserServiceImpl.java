package com.hexaware.roadready.service.impl;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hexaware.roadready.dto.UserDTO;
import com.hexaware.roadready.entity.User;
import com.hexaware.roadready.repository.UserRepository;
import com.hexaware.roadready.service.UserService;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public UserDTO addUser(UserDTO dto) {

        User user = new User();

        user.setFirstName(dto.getFirstName());
        user.setLastName(dto.getLastName());
        user.setEmail(dto.getEmail());
        user.setPassword(dto.getPassword());
        user.setPhoneNumber(dto.getPhoneNumber());
        user.setRole(dto.getRole());
        User savedUser = userRepository.save(user);

        UserDTO responseDto = new UserDTO();

        responseDto.setFirstName(savedUser.getFirstName());
        responseDto.setLastName(savedUser.getLastName());
        responseDto.setEmail(savedUser.getEmail());
        responseDto.setPassword(savedUser.getPassword());
        responseDto.setPhoneNumber(savedUser.getPhoneNumber());
        responseDto.setRole(savedUser.getRole());

        return responseDto;
    }

    @Override
    public UserDTO updateUser(Long userId, UserDTO dto) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setFirstName(dto.getFirstName());
        user.setLastName(dto.getLastName());
        user.setEmail(dto.getEmail());
        user.setPassword(dto.getPassword());
        user.setPhoneNumber(dto.getPhoneNumber());
        user.setRole(dto.getRole());

        User updatedUser = userRepository.save(user);

        UserDTO responseDto = new UserDTO();

        responseDto.setFirstName(updatedUser.getFirstName());
        responseDto.setLastName(updatedUser.getLastName());
        responseDto.setEmail(updatedUser.getEmail());
        responseDto.setPassword(updatedUser.getPassword());
        responseDto.setPhoneNumber(updatedUser.getPhoneNumber());
        responseDto.setRole(updatedUser.getRole());

        return responseDto;
    }

    @Override
    public UserDTO getUserById(Long userId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        UserDTO dto = new UserDTO();

        dto.setFirstName(user.getFirstName());
        dto.setLastName(user.getLastName());
        dto.setEmail(user.getEmail());
        dto.setPassword(user.getPassword());
        dto.setPhoneNumber(user.getPhoneNumber());
        dto.setRole(user.getRole());

        return dto;
    }

    @Override
    public List<UserDTO> getAllUsers() {

        List<User> users = userRepository.findAll();

        List<UserDTO> dtoList = new ArrayList<>();

        for (User user : users) {

            UserDTO dto = new UserDTO();

            dto.setFirstName(user.getFirstName());
            dto.setLastName(user.getLastName());
            dto.setEmail(user.getEmail());
            dto.setPassword(user.getPassword());
            dto.setPhoneNumber(user.getPhoneNumber());
            dto.setRole(user.getRole());

            dtoList.add(dto);
        }

        return dtoList;
    }

    @Override
    public void deleteUser(Long userId) {
        userRepository.deleteById(userId);
    }
}