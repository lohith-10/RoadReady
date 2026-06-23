package com.hexaware.roadready.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserDTO {
	
	@NotBlank(message = "First name cannot be empty")
    private String firstName;

    private String lastName;

    private String email;

    private String password;

    private String phoneNumber;

    private String role;
}