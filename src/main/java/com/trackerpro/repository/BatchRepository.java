package com.trackerpro.repository;

import com.trackerpro.entity.Batch;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface BatchRepository extends JpaRepository<Batch, String> {
    
    Optional<Batch> findByBatchCode(String batchCode);
    
    List<Batch> findByStatus(Batch.BatchStatus status);
    
    List<Batch> findByCourse_CourseId(String courseId);
    
    boolean existsByBatchCode(String batchCode);
    
    @Query("SELECT COUNT(b) FROM Batch b WHERE b.status = :status")
    long countByStatus(@Param("status") Batch.BatchStatus status);
    
    @Query("SELECT b FROM Batch b WHERE b.startDate >= :date")
    List<Batch> findUpcomingBatches(@Param("date") LocalDate date);
    
    @Query("SELECT b FROM Batch b WHERE b.status = 'ONGOING' ORDER BY b.startDate")
    List<Batch> findOngoingBatches();
}