package com.trackerpro.controller;

import com.trackerpro.dto.ApiResponse;
import com.trackerpro.entity.Batch;
import com.trackerpro.service.BatchService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/batches")
@CrossOrigin(origins = "*")
public class BatchController {
    
    @Autowired
    private BatchService batchService;
    
    @GetMapping("/all")
    public ResponseEntity<ApiResponse<List<Batch>>> getAllBatches(HttpSession session) {
        try {
            // Check if user is admin
            String userRole = (String) session.getAttribute("userRole");
            if (!"ADMIN".equals(userRole)) {
                return ResponseEntity.status(403)
                    .body(ApiResponse.error("Access denied. Admin role required."));
            }
            
            List<Batch> batches = batchService.getAllBatches();
            return ResponseEntity.ok(ApiResponse.success("Batches retrieved successfully", batches));
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                .body(ApiResponse.error("Failed to retrieve batches: " + e.getMessage()));
        }
    }
    
    @GetMapping("/ongoing")
    public ResponseEntity<ApiResponse<List<Batch>>> getOngoingBatches(HttpSession session) {
        try {
            // Check if user is admin
            String userRole = (String) session.getAttribute("userRole");
            if (!"ADMIN".equals(userRole)) {
                return ResponseEntity.status(403)
                    .body(ApiResponse.error("Access denied. Admin role required."));
            }
            
            List<Batch> ongoingBatches = batchService.getOngoingBatches();
            return ResponseEntity.ok(ApiResponse.success("Ongoing batches retrieved successfully", ongoingBatches));
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                .body(ApiResponse.error("Failed to retrieve ongoing batches: " + e.getMessage()));
        }
    }
    
    @GetMapping("/course/{courseId}")
    public ResponseEntity<ApiResponse<List<Batch>>> getBatchesByCourse(
            @PathVariable String courseId, 
            HttpSession session) {
        
        try {
            // Check if user is admin
            String userRole = (String) session.getAttribute("userRole");
            if (!"ADMIN".equals(userRole)) {
                return ResponseEntity.status(403)
                    .body(ApiResponse.error("Access denied. Admin role required."));
            }
            
            List<Batch> batches = batchService.getBatchesByCourse(courseId);
            return ResponseEntity.ok(ApiResponse.success("Course batches retrieved successfully", batches));
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                .body(ApiResponse.error("Failed to retrieve course batches: " + e.getMessage()));
        }
    }
    
    @PostMapping
    public ResponseEntity<ApiResponse<Batch>> createBatch(
            @Valid @RequestBody Batch batch, 
            HttpSession session) {
        
        try {
            // Check if user is admin
            String userRole = (String) session.getAttribute("userRole");
            if (!"ADMIN".equals(userRole)) {
                return ResponseEntity.status(403)
                    .body(ApiResponse.error("Access denied. Admin role required."));
            }
            
            String createdBy = (String) session.getAttribute("userId");
            batch.setCreatedBy(createdBy);
            
            Batch createdBatch = batchService.createBatch(batch);
            return ResponseEntity.ok(ApiResponse.success("Batch created successfully", createdBatch));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                .body(ApiResponse.error(e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                .body(ApiResponse.error("Failed to create batch: " + e.getMessage()));
        }
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Batch>> updateBatch(
            @PathVariable String id, 
            @Valid @RequestBody Batch batch, 
            HttpSession session) {
        
        try {
            // Check if user is admin
            String userRole = (String) session.getAttribute("userRole");
            if (!"ADMIN".equals(userRole)) {
                return ResponseEntity.status(403)
                    .body(ApiResponse.error("Access denied. Admin role required."));
            }
            
            Batch updatedBatch = batchService.updateBatch(id, batch);
            return ResponseEntity.ok(ApiResponse.success("Batch updated successfully", updatedBatch));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                .body(ApiResponse.error(e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                .body(ApiResponse.error("Failed to update batch: " + e.getMessage()));
        }
    }
    
    @PostMapping("/{id}/start")
    public ResponseEntity<ApiResponse<Void>> startBatch(@PathVariable String id, HttpSession session) {
        try {
            // Check if user is admin
            String userRole = (String) session.getAttribute("userRole");
            if (!"ADMIN".equals(userRole)) {
                return ResponseEntity.status(403)
                    .body(ApiResponse.error("Access denied. Admin role required."));
            }
            
            batchService.startBatch(id);
            return ResponseEntity.ok(ApiResponse.success("Batch started successfully"));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                .body(ApiResponse.error(e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                .body(ApiResponse.error("Failed to start batch: " + e.getMessage()));
        }
    }
    
    @PostMapping("/{id}/complete")
    public ResponseEntity<ApiResponse<Void>> completeBatch(@PathVariable String id, HttpSession session) {
        try {
            // Check if user is admin
            String userRole = (String) session.getAttribute("userRole");
            if (!"ADMIN".equals(userRole)) {
                return ResponseEntity.status(403)
                    .body(ApiResponse.error("Access denied. Admin role required."));
            }
            
            batchService.completeBatch(id);
            return ResponseEntity.ok(ApiResponse.success("Batch completed successfully"));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                .body(ApiResponse.error(e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                .body(ApiResponse.error("Failed to complete batch: " + e.getMessage()));
        }
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Batch>> getBatchById(@PathVariable String id, HttpSession session) {
        try {
            // Check if user is admin
            String userRole = (String) session.getAttribute("userRole");
            if (!"ADMIN".equals(userRole)) {
                return ResponseEntity.status(403)
                    .body(ApiResponse.error("Access denied. Admin role required."));
            }
            
            return batchService.getBatchById(id)
                .map(batch -> ResponseEntity.ok(ApiResponse.success("Batch found", batch)))
                .orElse(ResponseEntity.notFound().build());
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                .body(ApiResponse.error("Failed to retrieve batch: " + e.getMessage()));
        }
    }
}