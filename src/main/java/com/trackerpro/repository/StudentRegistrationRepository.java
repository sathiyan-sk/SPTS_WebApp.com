package com.trackerpro.repository;

import com.trackerpro.entity.StudentRegistration;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRegistrationRepository extends JpaRepository<StudentRegistration, String> {
    
    Optional<StudentRegistration> findByEmail(String email);
    
    List<StudentRegistration> findByStatus(StudentRegistration.RegistrationStatus status);
    
    List<StudentRegistration> findByStatusOrderByCreatedAtDesc(StudentRegistration.RegistrationStatus status);
    
    boolean existsByEmail(String email);
    
    @Query("SELECT COUNT(sr) FROM StudentRegistration sr WHERE sr.status = :status")
    long countByStatus(@Param("status") StudentRegistration.RegistrationStatus status);
    
    @Query("SELECT sr FROM StudentRegistration sr WHERE sr.createdAt >= :date")
    List<StudentRegistration> findRegistrationsAfterDate(@Param("date") LocalDateTime date);
    
    @Query("SELECT COUNT(sr) FROM StudentRegistration sr WHERE sr.createdAt >= :startDate AND sr.createdAt <= :endDate")
    long countRegistrationsBetweenDates(@Param("startDate") LocalDateTime startDate, @Param("endDate") LocalDateTime endDate);
}