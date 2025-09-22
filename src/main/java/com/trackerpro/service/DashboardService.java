package com.trackerpro.service;

import com.trackerpro.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class DashboardService {
    
    @Autowired
    private UserService userService;
    
    @Autowired
    private StudentRegistrationService registrationService;
    
    public Map<String, Object> getDashboardStats() {
        Map<String, Object> stats = new HashMap<>();
        
        // User statistics
        stats.put("totalUsers", userService.getTotalUsers());
        stats.put("activeUsers", userService.getActiveUserCount());
        stats.put("totalStudents", userService.getUserCountByRole(User.UserRole.STUDENT));
        stats.put("totalFaculty", userService.getUserCountByRole(User.UserRole.FACULTY));
        stats.put("totalHR", userService.getUserCountByRole(User.UserRole.HR));
        
        // Registration statistics
        stats.put("totalRegistrations", registrationService.getTotalRegistrations());
        stats.put("pendingRegistrations", registrationService.getPendingCount());
        
        // Additional stats can be added here
        stats.put("activeBatches", 0); // Will be implemented when batch service is ready
        stats.put("activeCourses", 0); // Will be implemented when course service is ready
        
        return stats;
    }
}