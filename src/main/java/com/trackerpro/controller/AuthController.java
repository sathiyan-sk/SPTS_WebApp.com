package com.trackerpro.controller;

import com.trackerpro.dto.ApiResponse;
import com.trackerpro.dto.LoginRequest;
import com.trackerpro.entity.User;
import com.trackerpro.service.AuthService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {
    
    @Autowired
    private AuthService authService;
    
    @PostMapping("/login")
    public ResponseEntity<ApiResponse<Map<String, Object>>> login(
            @Valid @RequestBody LoginRequest loginRequest, 
            HttpSession session) {
        
        try {
            Optional<User> userOpt = authService.authenticate(loginRequest);
            
            if (userOpt.isPresent()) {
                User user = userOpt.get();
                
                // Store user info in session
                session.setAttribute("userId", user.getUserId());
                session.setAttribute("userEmail", user.getEmail());
                session.setAttribute("userRole", user.getRole().toString());  // Convert enum to string
                session.setAttribute("userName", user.getFullName());
                
                Map<String, Object> responseData = new HashMap<>();
                responseData.put("userId", user.getUserId());
                responseData.put("email", user.getEmail());
                responseData.put("fullName", user.getFullName());
                responseData.put("role", user.getRole());
                responseData.put("redirectUrl", getRedirectUrl(user.getRole()));
                
                return ResponseEntity.ok(ApiResponse.success("Login successful", responseData));
            } else {
                return ResponseEntity.badRequest()
                    .body(ApiResponse.error("Invalid email or password"));
            }
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                .body(ApiResponse.error("Login failed: " + e.getMessage()));
        }
    }
    
    @PostMapping("/logout")
    public ResponseEntity<ApiResponse<Void>> logout(HttpSession session) {
        try {
            session.invalidate();
            return ResponseEntity.ok(ApiResponse.success("Logout successful"));
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                .body(ApiResponse.error("Logout failed: " + e.getMessage()));
        }
    }
    
    @GetMapping("/session")
    public ResponseEntity<ApiResponse<Map<String, Object>>> getSessionInfo(HttpSession session) {
        try {
            String userId = (String) session.getAttribute("userId");
            if (userId != null) {
                Map<String, Object> sessionData = new HashMap<>();
                sessionData.put("userId", userId);
                sessionData.put("userEmail", session.getAttribute("userEmail"));
                sessionData.put("userRole", session.getAttribute("userRole"));
                sessionData.put("userName", session.getAttribute("userName"));
                
                return ResponseEntity.ok(ApiResponse.success("Session valid", sessionData));
            } else {
                return ResponseEntity.status(401)
                    .body(ApiResponse.error("No active session"));
            }
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                .body(ApiResponse.error("Session check failed: " + e.getMessage()));
        }
    }
    
    private String getRedirectUrl(User.UserRole role) {
        switch (role) {
            case ADMIN:
                return "/adminDashboard.html";
            case FACULTY:
                return "/facultyDashboard.html"; // To be implemented
            case HR:
                return "/hrDashboard.html"; // To be implemented
            case STUDENT:
                return "/studentDashboard.html"; // To be implemented
            default:
                return "/index.html";
        }
    }
}