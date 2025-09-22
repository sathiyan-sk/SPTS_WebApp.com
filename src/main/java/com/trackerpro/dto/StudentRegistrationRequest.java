package com.trackerpro.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDate;

public class StudentRegistrationRequest {
    
    @NotBlank(message = "First name is required")
    @Size(min = 2, max = 30, message = "First name must be between 2 and 30 characters")
    private String firstName;
    
    @Size(max = 30, message = "Last name cannot exceed 30 characters")
    private String lastName;
    
    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    @Size(min = 6, max = 50, message = "Email must be between 6 and 50 characters")
    private String email;
    
    @NotBlank(message = "Password is required")
    @Size(min = 6, max = 30, message = "Password must be between 6 and 30 characters")
    private String password;
    
    @NotBlank(message = "Gender is required")
    private String gender;
    
    private LocalDate dateOfBirth;
    
    @Size(max = 50, message = "Location cannot exceed 50 characters")
    private String location;
    
    @NotBlank(message = "Mobile number is required")
    @Pattern(regexp = "^[0-9]{10}$", message = "Mobile number must be 10 digits")
    private String mobileNo;
    
    @Min(value = 20, message = "Age must be at least 20")
    @Max(value = 25, message = "Age cannot exceed 25")
    private Integer age;
    
    // Default constructor
    public StudentRegistrationRequest() {}
    
    // Getters and Setters
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    
    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }
    
    public LocalDate getDateOfBirth() { return dateOfBirth; }
    public void setDateOfBirth(LocalDate dateOfBirth) { this.dateOfBirth = dateOfBirth; }
    
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    
    public String getMobileNo() { return mobileNo; }
    public void setMobileNo(String mobileNo) { this.mobileNo = mobileNo; }
    
    public Integer getAge() { return age; }
    public void setAge(Integer age) { this.age = age; }
}