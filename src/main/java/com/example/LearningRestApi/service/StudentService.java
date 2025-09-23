package com.example.LearningRestApi.service;

import com.example.LearningRestApi.dto.StudentDto;

import java.util.List;

public interface StudentService
{
    List<StudentDto> getAllStudents();
}
