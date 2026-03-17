package com.bank.bankingwallet.service;

import com.bank.bankingwallet.dto.LoginRequest;
import com.bank.bankingwallet.dto.RegisterRequest;
import com.bank.bankingwallet.entity.User;
import com.bank.bankingwallet.repository.UserRepository;
import com.bank.bankingwallet.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    private final AuthenticationManager authenticationManager;

    //register
    public Map<String ,String > register(RegisterRequest request){

        //email already exist karta hai?
        if(userRepository.existsByEmail(request.getEmail())){
            throw new RuntimeException("Email already registerred");
        }
        //user banao

        User user=new User();
        user.setFullName(request.getFullName());
        user.setEmail(request.getEmail());
        user.setPhone(request.getPhone());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(User.Role.USER);

        userRepository.save(user);

        //token banao aur bhejo

        String token=jwtUtil.generateToken(user.getEmail());

        Map<String,String>response=new HashMap<>();
        response.put("token",token);
        response.put("message","Registration Successfully..!");
        return response;
    }

    //login
    public Map<String,String >login(LoginRequest request){
        //verify the email and password

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()));

        //token banao
        String token =jwtUtil.generateToken(request.getEmail());
        Map<String,String> response=new HashMap<>();
        response.put("token",token);
        response.put("message","Login Successfully..!");
        return response;
    }
}
