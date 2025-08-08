package com.tarunvenkatsai.store.dtos;

import com.tarunvenkatsai.store.validation.Lowercase;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class RegisterUserRequest {
    @NotBlank(message = "Name is Required")
    @Size(max = 255,message = "Name must be less than 255 characters")
    private String name;

    @NotBlank(message = "Email is Required")
    @Email(message = "Email must be valid")
    @Lowercase(message = "Email must be in lowercase")
    private String email;

    @NotBlank(message = "Password is required")
    @Size(min = 6,max = 25,message = "Password must be more than 6 characters and less than 25 characters")
    private String password;
}
