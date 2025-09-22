package com.trackerpro.repository;

import com.trackerpro.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CourseRepository extends JpaRepository<Course, String> {
    
    Optional<Course> findByCourseCode(String courseCode);
    
    List<Course> findByStatus(Course.CourseStatus status);
    
    List<Course> findByCategory(String category);
    
    boolean existsByCourseCode(String courseCode);
    
    @Query("SELECT COUNT(c) FROM Course c WHERE c.status = :status")
    long countByStatus(@Param("status") Course.CourseStatus status);
    
    @Query("SELECT c FROM Course c WHERE c.status = 'ACTIVE' ORDER BY c.createdAt DESC")
    List<Course> findActiveCourses();
}