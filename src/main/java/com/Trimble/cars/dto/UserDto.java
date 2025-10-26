package com.Trimble.cars.dto;

import lombok.Data;

import java.util.Set;

import com.Trimble.cars.entity.User.Role;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Data
public class UserDto {
    @NotBlank
    private String username;
    @NotBlank
    @Size(min = 6)
    private String password;
    
    private Set<Role> roles;
 
}