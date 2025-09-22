package com.trackerpro.config;

import com.trackerpro.entity.User;
import com.trackerpro.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Override
    public void run(String... args) throws Exception {
        // Create default admin user if not exists
        if (!userRepository.existsByEmail("admin@trackerpro.com")) {
            User admin = new User();
            admin.setFirstName("Admin");
            admin.setLastName("User");
            admin.setEmail("admin@trackerpro.com");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setRole(User.UserRole.ADMIN);
            admin.setMobileNo("9999999999");
            admin.setIsActive(true);
            
            userRepository.save(admin);
            System.out.println("Default admin user created:");
            System.out.println("Email: admin@trackerpro.com");
            System.out.println("Password: admin123");
        }
        
        // Create some sample faculty and HR users for testing
        if (!userRepository.existsByEmail("faculty@trackerpro.com")) {
            User faculty = new User();
            faculty.setFirstName("John");
            faculty.setLastName("Professor");
            faculty.setEmail("faculty@trackerpro.com");
            faculty.setPassword(passwordEncoder.encode("faculty123"));
            faculty.setRole(User.UserRole.FACULTY);
            faculty.setMobileNo("8888888888");
            faculty.setIsActive(true);
            
            userRepository.save(faculty);
            System.out.println("Sample faculty user created:");
            System.out.println("Email: faculty@trackerpro.com");
            System.out.println("Password: faculty123");
        }
        
        if (!userRepository.existsByEmail("hr@trackerpro.com")) {
            User hr = new User();
            hr.setFirstName("Sarah");
            hr.setLastName("HR Manager");
            hr.setEmail("hr@trackerpro.com");
            hr.setPassword(passwordEncoder.encode("hr123"));
            hr.setRole(User.UserRole.HR);
            hr.setMobileNo("7777777777");
            hr.setIsActive(true);
            
            userRepository.save(hr);
            System.out.println("Sample HR user created:");
            System.out.println("Email: hr@trackerpro.com");
            System.out.println("Password: hr123");
        }
    }
}