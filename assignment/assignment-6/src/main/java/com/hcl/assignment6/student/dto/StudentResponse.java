package com.hcl.assignment6.student.dto;

public class StudentResponse {

    private Long id;
    private String name;
    private String email;
    private Integer age;
    private String course;

    public StudentResponse() {
    }

    public StudentResponse(Long id, String name, String email, Integer age, String course) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.age = age;
        this.course = course;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public Integer getAge() {
        return age;
    }

    public String getCourse() {
        return course;
    }
}
