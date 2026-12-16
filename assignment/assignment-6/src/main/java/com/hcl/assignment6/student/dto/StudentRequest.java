package com.hcl.assignment6.student.dto;

import jakarta.validation.constraints.*;

public class StudentRequest {

    @NotBlank(message = "Student name is required")
    @Size(min = 2, max = 50, message = "Name must contain 2 to 50 characters")
    private String name;

    @NotBlank(message = "Email is required")
    @Email(message = "Enter a valid email address")
    private String email;

    @NotNull(message = "Age is required")
    @Min(value = 16, message = "Age must be at least 16")
    @Max(value = 60, message = "Age cannot exceed 60")
    private Integer age;

    @NotBlank(message = "Course is required")
    private String course;

    public StudentRequest() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }
}
