package com.bank.bankingwallet.dto;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class LoginRequest {

    @Email(message = "valid Email required")
    @NotBlank(message = "Email required")
    private String email;

    @NotBlank(message = "password required")
    private String password;
}
