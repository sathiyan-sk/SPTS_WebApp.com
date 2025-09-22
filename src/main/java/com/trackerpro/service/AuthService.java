package com.trackerpro.service;

import com.trackerpro.dto.LoginRequest;
import com.trackerpro.entity.User;
import com.trackerpro.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    public Optional<User> authenticate(LoginRequest loginRequest) {
        Optional<User> userOpt = userRepository.findByEmail(loginRequest.getEmail());
        
        if (userOpt.isPresent()) {
            User user = userOpt.get();
            if (user.getIsActive() && passwordEncoder.matches(loginRequest.getPassword(), user.getPassword())) {
                return Optional.of(user);
            }
        }
        
        return Optional.empty();
    }
    
    public boolean isAdminUser(String email) {
        Optional<User> userOpt = userRepository.findByEmail(email);
        return userOpt.isPresent() && userOpt.get().getRole() == User.UserRole.ADMIN;
    }
    
    public User createUser(String firstName, String lastName, String email, String password, User.UserRole role, String mobileNo) {
        User user = new User(firstName, lastName, email, passwordEncoder.encode(password), role, mobileNo);
        return userRepository.save(user);
    }
}