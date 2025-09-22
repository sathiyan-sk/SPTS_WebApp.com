package com.trackerpro.service;

import com.trackerpro.entity.User;
import com.trackerpro.entity.Course;
import com.trackerpro.entity.Batch;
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
    
    @Autowired
    private CourseService courseService;
    
    @Autowired
    private BatchService batchService;
    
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
        
        // Course statistics
        stats.put("totalCourses", courseService.getTotalCourses());
        stats.put("activeCourses", courseService.getCourseCountByStatus(Course.CourseStatus.ACTIVE));
        
        // Batch statistics
        stats.put("totalBatches", batchService.getTotalBatches());
        stats.put("ongoingBatches", batchService.getBatchCountByStatus(Batch.BatchStatus.ONGOING));
        stats.put("upcomingBatches", batchService.getBatchCountByStatus(Batch.BatchStatus.UPCOMING));
        
        return stats;
    }
}