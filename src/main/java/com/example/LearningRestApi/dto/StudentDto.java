package com.example.LearningRestApi.dto;

import lombok.AllArgsConstructor;
import lombok.Data;


public class StudentDto {


    private Long id;
    private  String name;
    private String email;


    public StudentDto(int id, String name, String email) {
        this.id= (long) id;
        this.name=name;
        this.email=email;


    }

    // Getters and setters
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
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
}


