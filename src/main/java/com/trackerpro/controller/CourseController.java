package com.trackerpro.controller;

import com.trackerpro.dto.ApiResponse;
import com.trackerpro.entity.Course;
import com.trackerpro.service.CourseService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/courses")
@CrossOrigin(origins = "*")
public class CourseController {
    
    @Autowired
    private CourseService courseService;
    
    @GetMapping("/all")
    public ResponseEntity<ApiResponse<List<Course>>> getAllCourses(HttpSession session) {
        try {
            // Check if user is admin
            String userRole = (String) session.getAttribute("userRole");
            if (!"ADMIN".equals(userRole)) {
                return ResponseEntity.status(403)
                    .body(ApiResponse.error("Access denied. Admin role required."));
            }
            
            List<Course> courses = courseService.getAllCourses();
            return ResponseEntity.ok(ApiResponse.success("Courses retrieved successfully", courses));
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                .body(ApiResponse.error("Failed to retrieve courses: " + e.getMessage()));
        }
    }
    
    @GetMapping("/active")
    public ResponseEntity<ApiResponse<List<Course>>> getActiveCourses(HttpSession session) {
        try {
            // Check if user is admin
            String userRole = (String) session.getAttribute("userRole");
            if (!"ADMIN".equals(userRole)) {
                return ResponseEntity.status(403)
                    .body(ApiResponse.error("Access denied. Admin role required."));
            }
            
            List<Course> activeCourses = courseService.getActiveCourses();
            return ResponseEntity.ok(ApiResponse.success("Active courses retrieved successfully", activeCourses));
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                .body(ApiResponse.error("Failed to retrieve active courses: " + e.getMessage()));
        }
    }
    
    @PostMapping
    public ResponseEntity<ApiResponse<Course>> createCourse(
            @Valid @RequestBody Course course, 
            HttpSession session) {
        
        try {
            // Check if user is admin
            String userRole = (String) session.getAttribute("userRole");
            if (!"ADMIN".equals(userRole)) {
                return ResponseEntity.status(403)
                    .body(ApiResponse.error("Access denied. Admin role required."));
            }
            
            String createdBy = (String) session.getAttribute("userId");
            course.setCreatedBy(createdBy);
            
            Course createdCourse = courseService.createCourse(course);
            return ResponseEntity.ok(ApiResponse.success("Course created successfully", createdCourse));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                .body(ApiResponse.error(e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                .body(ApiResponse.error("Failed to create course: " + e.getMessage()));
        }
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Course>> updateCourse(
            @PathVariable String id, 
            @Valid @RequestBody Course course, 
            HttpSession session) {
        
        try {
            // Check if user is admin
            String userRole = (String) session.getAttribute("userRole");
            if (!"ADMIN".equals(userRole)) {
                return ResponseEntity.status(403)
                    .body(ApiResponse.error("Access denied. Admin role required."));
            }
            
            Course updatedCourse = courseService.updateCourse(id, course);
            return ResponseEntity.ok(ApiResponse.success("Course updated successfully", updatedCourse));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                .body(ApiResponse.error(e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                .body(ApiResponse.error("Failed to update course: " + e.getMessage()));
        }
    }
    
    @PostMapping("/{id}/activate")
    public ResponseEntity<ApiResponse<Void>> activateCourse(@PathVariable String id, HttpSession session) {
        try {
            // Check if user is admin
            String userRole = (String) session.getAttribute("userRole");
            if (!"ADMIN".equals(userRole)) {
                return ResponseEntity.status(403)
                    .body(ApiResponse.error("Access denied. Admin role required."));
            }
            
            courseService.activateCourse(id);
            return ResponseEntity.ok(ApiResponse.success("Course activated successfully"));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                .body(ApiResponse.error(e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                .body(ApiResponse.error("Failed to activate course: " + e.getMessage()));
        }
    }
    
    @PostMapping("/{id}/deactivate")
    public ResponseEntity<ApiResponse<Void>> deactivateCourse(@PathVariable String id, HttpSession session) {
        try {
            // Check if user is admin
            String userRole = (String) session.getAttribute("userRole");
            if (!"ADMIN".equals(userRole)) {
                return ResponseEntity.status(403)
                    .body(ApiResponse.error("Access denied. Admin role required."));
            }
            
            courseService.deactivateCourse(id);
            return ResponseEntity.ok(ApiResponse.success("Course deactivated successfully"));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                .body(ApiResponse.error(e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                .body(ApiResponse.error("Failed to deactivate course: " + e.getMessage()));
        }
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Course>> getCourseById(@PathVariable String id, HttpSession session) {
        try {
            // Check if user is admin
            String userRole = (String) session.getAttribute("userRole");
            if (!"ADMIN".equals(userRole)) {
                return ResponseEntity.status(403)
                    .body(ApiResponse.error("Access denied. Admin role required."));
            }
            
            return courseService.getCourseById(id)
                .map(course -> ResponseEntity.ok(ApiResponse.success("Course found", course)))
                .orElse(ResponseEntity.notFound().build());
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                .body(ApiResponse.error("Failed to retrieve course: " + e.getMessage()));
        }
    }
}