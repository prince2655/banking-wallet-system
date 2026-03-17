package com.bank.bankingwallet.controller;


import com.bank.bankingwallet.dto.LoginRequest;
import com.bank.bankingwallet.dto.RegisterRequest;
import com.bank.bankingwallet.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<Map<String,String>> register(
            @Valid @RequestBody RegisterRequest request){
        System.out.println("Register ApI called");
        return ResponseEntity.ok(authService.register(request));
    }
    @PostMapping("/login")
    public ResponseEntity<Map<String,String>> login(
            @Valid @RequestBody LoginRequest request){
        System.out.println("Login API called");
        return ResponseEntity.ok(authService.login(request));
    }

}
