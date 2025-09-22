package com.trackerpro.service;

import com.trackerpro.dto.StudentRegistrationRequest;
import com.trackerpro.entity.StudentRegistration;
import com.trackerpro.entity.User;
import com.trackerpro.repository.StudentRegistrationRepository;
import com.trackerpro.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class StudentRegistrationService {
    
    @Autowired
    private StudentRegistrationRepository registrationRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    public StudentRegistration createRegistration(StudentRegistrationRequest request) {
        // Check if email already exists
        if (registrationRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already registered");
        }
        
        StudentRegistration registration = new StudentRegistration();
        registration.setFirstName(request.getFirstName());
        registration.setLastName(request.getLastName());
        registration.setEmail(request.getEmail());
        registration.setPassword(passwordEncoder.encode(request.getPassword()));
        registration.setGender(request.getGender());
        registration.setDateOfBirth(request.getDateOfBirth());
        registration.setLocation(request.getLocation());
        registration.setMobileNo(request.getMobileNo());
        registration.setAge(request.getAge());
        
        return registrationRepository.save(registration);
    }
    
    public List<StudentRegistration> getAllRegistrations() {
        return registrationRepository.findAll();
    }
    
    public List<StudentRegistration> getPendingRegistrations() {
        return registrationRepository.findByStatusOrderByCreatedAtDesc(StudentRegistration.RegistrationStatus.PENDING);
    }
    
    public Optional<StudentRegistration> getRegistrationById(String id) {
        return registrationRepository.findById(id);
    }
    
    public StudentRegistration approveRegistration(String registrationId, String approvedBy) {
        Optional<StudentRegistration> regOpt = registrationRepository.findById(registrationId);
        if (regOpt.isEmpty()) {
            throw new RuntimeException("Registration not found");
        }
        
        StudentRegistration registration = regOpt.get();
        registration.setStatus(StudentRegistration.RegistrationStatus.APPROVED);
        registration.setApprovedBy(approvedBy);
        registration.setApprovedAt(LocalDateTime.now());
        
        // Create user account
        User user = new User(
            registration.getFirstName(),
            registration.getLastName(),
            registration.getEmail(),
            registration.getPassword(), // Already encoded
            User.UserRole.STUDENT,
            registration.getMobileNo()
        );
        userRepository.save(user);
        
        return registrationRepository.save(registration);
    }
    
    public StudentRegistration rejectRegistration(String registrationId, String rejectionReason) {
        Optional<StudentRegistration> regOpt = registrationRepository.findById(registrationId);
        if (regOpt.isEmpty()) {
            throw new RuntimeException("Registration not found");
        }
        
        StudentRegistration registration = regOpt.get();
        registration.setStatus(StudentRegistration.RegistrationStatus.REJECTED);
        registration.setRejectionReason(rejectionReason);
        
        return registrationRepository.save(registration);
    }
    
    public long getPendingCount() {
        return registrationRepository.countByStatus(StudentRegistration.RegistrationStatus.PENDING);
    }
    
    public long getTotalRegistrations() {
        return registrationRepository.count();
    }
}