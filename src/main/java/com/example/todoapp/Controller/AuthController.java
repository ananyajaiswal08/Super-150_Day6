package com.example.todoapp.Controller;

import com.example.todoapp.Dto.RegisterRequest;
import com.example.todoapp.Dto.UserResponseDto;
import com.example.todoapp.Model.UserModel;
import com.example.todoapp.Service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService AuthService;

    @PostMapping("/register")
    public UserResponseDto register(@RequestBody RegisterRequest request) {

        return AuthService.register(request);
    }


    @PostMapping("/login")
    public String login(@RequestBody UserModel user) {

        boolean valid = AuthService.login(user.getUsername(), user.getPassword());

        if (valid) {
            return "Login Successful";
        }

        return "Invalid Credentials";
    }
}
