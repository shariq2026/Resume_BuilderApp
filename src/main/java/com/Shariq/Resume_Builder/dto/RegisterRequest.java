package com.Shariq.Resume_Builder.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class RegisterRequest {
    @Size(min=2, max=20, message="Name must be between 2 and 20 characters")
    @NotBlank(message="Name is required")
    private String name;
    @Email(message="Email should be required")
    @NotBlank(message="Email is required")
    private String email;
    @NotBlank(message="Password is required")
    @Size(min=6, max=20, message="Password must be between 6 and 20 characters")
    private String password;
    @NotBlank(message="Email is required")
    private String profileImageUrl;
}
