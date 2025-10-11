package com.example.LearningRestApi.service;

import com.example.LearningRestApi.dto.AddStudentRequestDto;
import com.example.LearningRestApi.dto.StudentDto;

import java.util.List;
import java.util.Map;
import java.util.Objects;

public interface StudentService
{
    List<StudentDto> getAllStudents();

    StudentDto getStudentById(Long id);

    StudentDto createdNewStudent(AddStudentRequestDto addStudentRequestDto);

    void deleteStudentById(Long id);

    StudentDto updateStudent(Long id, AddStudentRequestDto addStudentRequestDto);

    StudentDto updatePartialStudent(Long id, Map<String,Object> updates);
}
