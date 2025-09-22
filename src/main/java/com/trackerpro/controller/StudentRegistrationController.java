package com.trackerpro.controller;

import com.trackerpro.dto.ApiResponse;
import com.trackerpro.dto.StudentRegistrationRequest;
import com.trackerpro.entity.StudentRegistration;
import com.trackerpro.service.StudentRegistrationService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.HashMap;

@RestController
@RequestMapping("/api/registrations")
@CrossOrigin(origins = "*")
public class StudentRegistrationController {
    
    @Autowired
    private StudentRegistrationService registrationService;
    
    @PostMapping("/register")
    public ResponseEntity<ApiResponse<StudentRegistration>> registerStudent(
            @Valid @RequestBody StudentRegistrationRequest request) {
        
        try {
            StudentRegistration registration = registrationService.createRegistration(request);
            return ResponseEntity.ok(ApiResponse.success("Registration successful", registration));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                .body(ApiResponse.error(e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                .body(ApiResponse.error("Registration failed: " + e.getMessage()));
        }
    }
    
    @GetMapping("/all")
    public ResponseEntity<ApiResponse<List<StudentRegistration>>> getAllRegistrations(HttpSession session) {
        try {
            // Check if user is admin
            String userRole = (String) session.getAttribute("userRole");
            if (!"ADMIN".equals(userRole)) {
                return ResponseEntity.status(403)
                    .body(ApiResponse.error("Access denied. Admin role required."));
            }
            
            List<StudentRegistration> registrations = registrationService.getAllRegistrations();
            return ResponseEntity.ok(ApiResponse.success("Registrations retrieved successfully", registrations));
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                .body(ApiResponse.error("Failed to retrieve registrations: " + e.getMessage()));
        }
    }
    
    @GetMapping("/pending")
    public ResponseEntity<ApiResponse<List<StudentRegistration>>> getPendingRegistrations(HttpSession session) {
        try {
            // Check if user is admin
            String userRole = (String) session.getAttribute("userRole");
            if (!"ADMIN".equals(userRole)) {
                return ResponseEntity.status(403)
                    .body(ApiResponse.error("Access denied. Admin role required."));
            }
            
            List<StudentRegistration> pendingRegistrations = registrationService.getPendingRegistrations();
            return ResponseEntity.ok(ApiResponse.success("Pending registrations retrieved successfully", pendingRegistrations));
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                .body(ApiResponse.error("Failed to retrieve pending registrations: " + e.getMessage()));
        }
    }
    
    @PostMapping("/{id}/approve")
    public ResponseEntity<ApiResponse<StudentRegistration>> approveRegistration(
            @PathVariable String id, HttpSession session) {
        
        try {
            // Check if user is admin
            String userRole = (String) session.getAttribute("userRole");
            if (!"ADMIN".equals(userRole)) {
                return ResponseEntity.status(403)
                    .body(ApiResponse.error("Access denied. Admin role required."));
            }
            
            String approvedBy = (String) session.getAttribute("userName");
            StudentRegistration approved = registrationService.approveRegistration(id, approvedBy);
            return ResponseEntity.ok(ApiResponse.success("Registration approved successfully", approved));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                .body(ApiResponse.error(e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                .body(ApiResponse.error("Failed to approve registration: " + e.getMessage()));
        }
    }
    
    @PostMapping("/{id}/reject")
    public ResponseEntity<ApiResponse<StudentRegistration>> rejectRegistration(
            @PathVariable String id, 
            @RequestBody Map<String, String> requestBody,
            HttpSession session) {
        
        try {
            // Check if user is admin
            String userRole = (String) session.getAttribute("userRole");
            if (!"ADMIN".equals(userRole)) {
                return ResponseEntity.status(403)
                    .body(ApiResponse.error("Access denied. Admin role required."));
            }
            
            String rejectionReason = requestBody.getOrDefault("reason", "No reason provided");
            StudentRegistration rejected = registrationService.rejectRegistration(id, rejectionReason);
            return ResponseEntity.ok(ApiResponse.success("Registration rejected successfully", rejected));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                .body(ApiResponse.error(e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                .body(ApiResponse.error("Failed to reject registration: " + e.getMessage()));
        }
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<StudentRegistration>> getRegistrationById(
            @PathVariable String id, HttpSession session) {
        
        try {
            // Check if user is admin
            String userRole = (String) session.getAttribute("userRole");
            if (!"ADMIN".equals(userRole)) {
                return ResponseEntity.status(403)
                    .body(ApiResponse.error("Access denied. Admin role required."));
            }
            
            return registrationService.getRegistrationById(id)
                .map(registration -> ResponseEntity.ok(ApiResponse.success("Registration found", registration)))
                .orElse(ResponseEntity.notFound().build());
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                .body(ApiResponse.error("Failed to retrieve registration: " + e.getMessage()));
        }
    }
}