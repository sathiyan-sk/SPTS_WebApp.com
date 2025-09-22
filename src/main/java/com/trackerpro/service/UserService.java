package com.trackerpro.service;

import com.trackerpro.entity.User;
import com.trackerpro.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class UserService {
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
    
    public List<User> getActiveUsers() {
        return userRepository.findByIsActiveTrue();
    }
    
    public List<User> getUsersByRole(User.UserRole role) {
        return userRepository.findByRoleAndIsActiveTrue(role);
    }
    
    public Optional<User> getUserById(String userId) {
        return userRepository.findById(userId);
    }
    
    public Optional<User> getUserByEmail(String email) {
        return userRepository.findByEmail(email);
    }
    
    public User createUser(User user) {
        if (userRepository.existsByEmail(user.getEmail())) {
            throw new RuntimeException("Email already exists");
        }
        
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userRepository.save(user);
    }
    
    public User updateUser(String userId, User updatedUser) {
        Optional<User> userOpt = userRepository.findById(userId);
        if (userOpt.isEmpty()) {
            throw new RuntimeException("User not found");
        }
        
        User existingUser = userOpt.get();
        existingUser.setFirstName(updatedUser.getFirstName());
        existingUser.setLastName(updatedUser.getLastName());
        existingUser.setMobileNo(updatedUser.getMobileNo());
        existingUser.setRole(updatedUser.getRole());
        
        return userRepository.save(existingUser);
    }
    
    public void deactivateUser(String userId) {
        Optional<User> userOpt = userRepository.findById(userId);
        if (userOpt.isPresent()) {
            User user = userOpt.get();
            user.setIsActive(false);
            userRepository.save(user);
        } else {
            throw new RuntimeException("User not found");
        }
    }
    
    public void activateUser(String userId) {
        Optional<User> userOpt = userRepository.findById(userId);
        if (userOpt.isPresent()) {
            User user = userOpt.get();
            user.setIsActive(true);
            userRepository.save(user);
        } else {
            throw new RuntimeException("User not found");
        }
    }
    
    // Statistics methods
    public long getTotalUsers() {
        return userRepository.count();
    }
    
    public long getActiveUserCount() {
        return userRepository.countActiveUsers();
    }
    
    public long getUserCountByRole(User.UserRole role) {
        return userRepository.countByRole(role);
    }
    
    public List<User> getFacultyUsers() {
        return userRepository.findByRoleAndIsActiveTrue(User.UserRole.FACULTY);
    }
    
    public List<User> getHRUsers() {
        return userRepository.findByRoleAndIsActiveTrue(User.UserRole.HR);
    }
    
    public List<User> getStudentUsers() {
        return userRepository.findByRoleAndIsActiveTrue(User.UserRole.STUDENT);
    }
}