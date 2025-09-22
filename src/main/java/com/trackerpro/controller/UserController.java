package com.trackerpro.controller;

import com.trackerpro.dto.ApiResponse;
import com.trackerpro.entity.User;
import com.trackerpro.service.UserService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "*")
public class UserController {
    
    @Autowired
    private UserService userService;
    
    @GetMapping("/all")
    public ResponseEntity<ApiResponse<List<User>>> getAllUsers(HttpSession session) {
        try {
            // Check if user is admin
            String userRole = (String) session.getAttribute("userRole");
            if (!"ADMIN".equals(userRole)) {
                return ResponseEntity.status(403)
                    .body(ApiResponse.error("Access denied. Admin role required."));
            }
            
            List<User> users = userService.getActiveUsers();
            return ResponseEntity.ok(ApiResponse.success("Users retrieved successfully", users));
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                .body(ApiResponse.error("Failed to retrieve users: " + e.getMessage()));
        }
    }
    
    @GetMapping("/faculty")
    public ResponseEntity<ApiResponse<List<User>>> getFacultyUsers(HttpSession session) {
        try {
            // Check if user is admin
            String userRole = (String) session.getAttribute("userRole");
            if (!"ADMIN".equals(userRole)) {
                return ResponseEntity.status(403)
                    .body(ApiResponse.error("Access denied. Admin role required."));
            }
            
            List<User> facultyUsers = userService.getFacultyUsers();
            return ResponseEntity.ok(ApiResponse.success("Faculty users retrieved successfully", facultyUsers));
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                .body(ApiResponse.error("Failed to retrieve faculty users: " + e.getMessage()));
        }
    }
    
    @GetMapping("/hr")
    public ResponseEntity<ApiResponse<List<User>>> getHRUsers(HttpSession session) {
        try {
            // Check if user is admin
            String userRole = (String) session.getAttribute("userRole");
            if (!"ADMIN".equals(userRole)) {
                return ResponseEntity.status(403)
                    .body(ApiResponse.error("Access denied. Admin role required."));
            }
            
            List<User> hrUsers = userService.getHRUsers();
            return ResponseEntity.ok(ApiResponse.success("HR users retrieved successfully", hrUsers));
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                .body(ApiResponse.error("Failed to retrieve HR users: " + e.getMessage()));
        }
    }
    
    @GetMapping("/students")
    public ResponseEntity<ApiResponse<List<User>>> getStudentUsers(HttpSession session) {
        try {
            // Check if user is admin
            String userRole = (String) session.getAttribute("userRole");
            if (!"ADMIN".equals(userRole)) {
                return ResponseEntity.status(403)
                    .body(ApiResponse.error("Access denied. Admin role required."));
            }
            
            List<User> studentUsers = userService.getStudentUsers();
            return ResponseEntity.ok(ApiResponse.success("Student users retrieved successfully", studentUsers));
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                .body(ApiResponse.error("Failed to retrieve student users: " + e.getMessage()));
        }
    }
    
    @PostMapping
    public ResponseEntity<ApiResponse<User>> createUser(@Valid @RequestBody User user, HttpSession session) {
        try {
            // Check if user is admin
            String userRole = (String) session.getAttribute("userRole");
            if (!"ADMIN".equals(userRole)) {
                return ResponseEntity.status(403)
                    .body(ApiResponse.error("Access denied. Admin role required."));
            }
            
            User createdUser = userService.createUser(user);
            return ResponseEntity.ok(ApiResponse.success("User created successfully", createdUser));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                .body(ApiResponse.error(e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                .body(ApiResponse.error("Failed to create user: " + e.getMessage()));
        }
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<User>> updateUser(
            @PathVariable String id, 
            @Valid @RequestBody User user, 
            HttpSession session) {
        
        try {
            // Check if user is admin
            String userRole = (String) session.getAttribute("userRole");
            if (!"ADMIN".equals(userRole)) {
                return ResponseEntity.status(403)
                    .body(ApiResponse.error("Access denied. Admin role required."));
            }
            
            User updatedUser = userService.updateUser(id, user);
            return ResponseEntity.ok(ApiResponse.success("User updated successfully", updatedUser));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                .body(ApiResponse.error(e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                .body(ApiResponse.error("Failed to update user: " + e.getMessage()));
        }
    }
    
    @PostMapping("/{id}/deactivate")
    public ResponseEntity<ApiResponse<Void>> deactivateUser(@PathVariable String id, HttpSession session) {
        try {
            // Check if user is admin
            String userRole = (String) session.getAttribute("userRole");
            if (!"ADMIN".equals(userRole)) {
                return ResponseEntity.status(403)
                    .body(ApiResponse.error("Access denied. Admin role required."));
            }
            
            userService.deactivateUser(id);
            return ResponseEntity.ok(ApiResponse.success("User deactivated successfully"));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                .body(ApiResponse.error(e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                .body(ApiResponse.error("Failed to deactivate user: " + e.getMessage()));
        }
    }
    
    @PostMapping("/{id}/activate")
    public ResponseEntity<ApiResponse<Void>> activateUser(@PathVariable String id, HttpSession session) {
        try {
            // Check if user is admin
            String userRole = (String) session.getAttribute("userRole");
            if (!"ADMIN".equals(userRole)) {
                return ResponseEntity.status(403)
                    .body(ApiResponse.error("Access denied. Admin role required."));
            }
            
            userService.activateUser(id);
            return ResponseEntity.ok(ApiResponse.success("User activated successfully"));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                .body(ApiResponse.error(e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                .body(ApiResponse.error("Failed to activate user: " + e.getMessage()));
        }
    }
}