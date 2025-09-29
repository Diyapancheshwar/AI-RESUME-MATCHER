package com.airesumematcher.service;

import com.airesumematcher.model.User;
import com.airesumematcher.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    // Register user
    public User register(User user) throws Exception {
        Optional<User> existingUser = userRepository.findByEmail(user.getEmail());
        if(existingUser.isPresent()) {
            throw new Exception("Email already registered");
        }
        return userRepository.save(user);
    }

    // Login user
    public User login(String email, String password) throws Exception {
        Optional<User> user = userRepository.findByEmail(email);
        if(user.isEmpty()) {
            throw new Exception("User not found");
        }
        if(!user.get().getPassword().equals(password)) {
            throw new Exception("Invalid password");
        }
        return user.get();
    }
}
