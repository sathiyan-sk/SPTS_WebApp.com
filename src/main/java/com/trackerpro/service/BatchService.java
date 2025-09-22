package com.trackerpro.service;

import com.trackerpro.entity.Batch;
import com.trackerpro.entity.Course;
import com.trackerpro.repository.BatchRepository;
import com.trackerpro.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class BatchService {
    
    @Autowired
    private BatchRepository batchRepository;
    
    @Autowired
    private CourseRepository courseRepository;
    
    public List<Batch> getAllBatches() {
        return batchRepository.findAll();
    }
    
    public List<Batch> getOngoingBatches() {
        return batchRepository.findOngoingBatches();
    }
    
    public List<Batch> getBatchesByStatus(Batch.BatchStatus status) {
        return batchRepository.findByStatus(status);
    }
    
    public List<Batch> getBatchesByCourse(String courseId) {
        return batchRepository.findByCourse_CourseId(courseId);
    }
    
    public List<Batch> getUpcomingBatches() {
        return batchRepository.findUpcomingBatches(LocalDate.now());
    }
    
    public Optional<Batch> getBatchById(String batchId) {
        return batchRepository.findById(batchId);
    }
    
    public Optional<Batch> getBatchByCode(String batchCode) {
        return batchRepository.findByBatchCode(batchCode);
    }
    
    public Batch createBatch(Batch batch) {
        if (batchRepository.existsByBatchCode(batch.getBatchCode())) {
            throw new RuntimeException("Batch code already exists");
        }
        
        // Validate course exists
        if (batch.getCourse() != null && batch.getCourse().getCourseId() != null) {
            Optional<Course> courseOpt = courseRepository.findById(batch.getCourse().getCourseId());
            if (courseOpt.isEmpty()) {
                throw new RuntimeException("Course not found");
            }
            batch.setCourse(courseOpt.get());
        } else {
            throw new RuntimeException("Course is required for batch creation");
        }
        
        return batchRepository.save(batch);
    }
    
    public Batch updateBatch(String batchId, Batch updatedBatch) {
        Optional<Batch> batchOpt = batchRepository.findById(batchId);
        if (batchOpt.isEmpty()) {
            throw new RuntimeException("Batch not found");
        }
        
        Batch existingBatch = batchOpt.get();
        
        // Check if batch code is being changed and if it already exists
        if (!existingBatch.getBatchCode().equals(updatedBatch.getBatchCode()) &&
            batchRepository.existsByBatchCode(updatedBatch.getBatchCode())) {
            throw new RuntimeException("Batch code already exists");
        }
        
        existingBatch.setBatchCode(updatedBatch.getBatchCode());
        existingBatch.setStartDate(updatedBatch.getStartDate());
        existingBatch.setEndDate(updatedBatch.getEndDate());
        existingBatch.setMaxCapacity(updatedBatch.getMaxCapacity());
        
        // Update course if provided
        if (updatedBatch.getCourse() != null && updatedBatch.getCourse().getCourseId() != null) {
            Optional<Course> courseOpt = courseRepository.findById(updatedBatch.getCourse().getCourseId());
            if (courseOpt.isPresent()) {
                existingBatch.setCourse(courseOpt.get());
            }
        }
        
        return batchRepository.save(existingBatch);
    }
    
    public void startBatch(String batchId) {
        Optional<Batch> batchOpt = batchRepository.findById(batchId);
        if (batchOpt.isPresent()) {
            Batch batch = batchOpt.get();
            batch.setStatus(Batch.BatchStatus.ONGOING);
            batchRepository.save(batch);
        } else {
            throw new RuntimeException("Batch not found");
        }
    }
    
    public void completeBatch(String batchId) {
        Optional<Batch> batchOpt = batchRepository.findById(batchId);
        if (batchOpt.isPresent()) {
            Batch batch = batchOpt.get();
            batch.setStatus(Batch.BatchStatus.COMPLETED);
            batchRepository.save(batch);
        } else {
            throw new RuntimeException("Batch not found");
        }
    }
    
    public void cancelBatch(String batchId) {
        Optional<Batch> batchOpt = batchRepository.findById(batchId);
        if (batchOpt.isPresent()) {
            Batch batch = batchOpt.get();
            batch.setStatus(Batch.BatchStatus.CANCELLED);
            batchRepository.save(batch);
        } else {
            throw new RuntimeException("Batch not found");
        }
    }
    
    // Statistics methods
    public long getTotalBatches() {
        return batchRepository.count();
    }
    
    public long getBatchCountByStatus(Batch.BatchStatus status) {
        return batchRepository.countByStatus(status);
    }
}