package com.bank.bankingwallet.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class RegisterRequest {

    @NotBlank(message="Full Name Required")
    private String fullName;

    @Email(message = "Valid Email Required")
    @NotBlank(message = "Email Required")
    private String email;

    @Size(min=6,message = "Password min 6 characters")
    @NotBlank(message = "Password Required")
    private String password;


    @NotBlank(message = "Phone Required")
    private String phone;



}
