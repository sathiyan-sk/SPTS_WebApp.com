package com.trackerpro.service;

import com.trackerpro.entity.Course;
import com.trackerpro.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class CourseService {
    
    @Autowired
    private CourseRepository courseRepository;
    
    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }
    
    public List<Course> getActiveCourses() {
        return courseRepository.findActiveCourses();
    }
    
    public List<Course> getCoursesByStatus(Course.CourseStatus status) {
        return courseRepository.findByStatus(status);
    }
    
    public Optional<Course> getCourseById(String courseId) {
        return courseRepository.findById(courseId);
    }
    
    public Optional<Course> getCourseByCode(String courseCode) {
        return courseRepository.findByCourseCode(courseCode);
    }
    
    public Course createCourse(Course course) {
        if (courseRepository.existsByCourseCode(course.getCourseCode())) {
            throw new RuntimeException("Course code already exists");
        }
        
        return courseRepository.save(course);
    }
    
    public Course updateCourse(String courseId, Course updatedCourse) {
        Optional<Course> courseOpt = courseRepository.findById(courseId);
        if (courseOpt.isEmpty()) {
            throw new RuntimeException("Course not found");
        }
        
        Course existingCourse = courseOpt.get();
        
        // Check if course code is being changed and if it already exists
        if (!existingCourse.getCourseCode().equals(updatedCourse.getCourseCode()) &&
            courseRepository.existsByCourseCode(updatedCourse.getCourseCode())) {
            throw new RuntimeException("Course code already exists");
        }
        
        existingCourse.setCourseCode(updatedCourse.getCourseCode());
        existingCourse.setCourseTitle(updatedCourse.getCourseTitle());
        existingCourse.setDescription(updatedCourse.getDescription());
        existingCourse.setDurationMonths(updatedCourse.getDurationMonths());
        existingCourse.setCategory(updatedCourse.getCategory());
        existingCourse.setPrerequisites(updatedCourse.getPrerequisites());
        
        return courseRepository.save(existingCourse);
    }
    
    public void activateCourse(String courseId) {
        Optional<Course> courseOpt = courseRepository.findById(courseId);
        if (courseOpt.isPresent()) {
            Course course = courseOpt.get();
            course.setStatus(Course.CourseStatus.ACTIVE);
            courseRepository.save(course);
        } else {
            throw new RuntimeException("Course not found");
        }
    }
    
    public void deactivateCourse(String courseId) {
        Optional<Course> courseOpt = courseRepository.findById(courseId);
        if (courseOpt.isPresent()) {
            Course course = courseOpt.get();
            course.setStatus(Course.CourseStatus.INACTIVE);
            courseRepository.save(course);
        } else {
            throw new RuntimeException("Course not found");
        }
    }
    
    // Statistics methods
    public long getTotalCourses() {
        return courseRepository.count();
    }
    
    public long getCourseCountByStatus(Course.CourseStatus status) {
        return courseRepository.countByStatus(status);
    }
}