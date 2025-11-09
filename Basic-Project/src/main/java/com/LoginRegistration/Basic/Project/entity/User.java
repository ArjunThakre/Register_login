package com.LoginRegistration.Basic.Project.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.NonNull;

@Entity
@Data
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Username is Required")
    @Size(min = 3, max = 20, message = "Username must be between 3 to 20 Character")
    private String username;

    @NotBlank(message = "Password cannot be blank")
    @Size(min = 3,message = "Password must be at least 4 character")
    private String password;

    @Email(message = "Email must be valid")
    @NotBlank(message = "Email must be required")
    private String email;
}
