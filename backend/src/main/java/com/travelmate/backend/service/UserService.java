package com.travelmate.backend.service;

import com.travelmate.backend.entity.User;
import com.travelmate.backend.repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // Register new user
    public User register(User user) {
        user.setPassword(encoder.encode(user.getPassword()));
        return userRepository.save(user);
    }

    // Validate login
    public User login(String email, String password) {
        User user = userRepository.findByEmail(email);
        if (user == null) return null;

        if (encoder.matches(password, user.getPassword())) {
            return user;
        }

        return null;
    }
}

