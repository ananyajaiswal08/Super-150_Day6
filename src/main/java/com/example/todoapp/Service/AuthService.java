package com.example.todoapp.Service;

import com.example.todoapp.Dto.RegisterRequest;
import com.example.todoapp.Dto.UserResponseDto;
import com.example.todoapp.Model.UserModel;
import com.example.todoapp.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    // ✅ REGISTER
    public UserResponseDto register(RegisterRequest request) {

        // check if username already exists
        Optional<UserModel> existingUser =
                userRepository.findByUsername(request.getUsername());

        if (existingUser.isPresent()) {
            throw new RuntimeException("Username already exists");
        }

        UserModel user = new UserModel();
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        UserModel saved = userRepository.save(user);

        return new UserResponseDto(saved.getId(), saved.getUsername());
    }

    // ✅ LOGIN
    public boolean login(String username, String password) {

        Optional<UserModel> user = userRepository.findByUsername(username);

        if (user.isPresent()) {
            UserModel foundUser = user.get();
            return passwordEncoder.matches(password, foundUser.getPassword());
        }


        return false;
    }
}
