package com.example.LearningRestApi.service.impl;

import com.example.LearningRestApi.dto.StudentDto;
import com.example.LearningRestApi.entity.Student;
import com.example.LearningRestApi.repository.StudentRepository;
import com.example.LearningRestApi.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

  private final StudentRepository studentRepository;

    @Override
    public List<StudentDto> getAllStudents() {
        List<Student> students=studentRepository.findAll();
        List<StudentDto> studentDtoList=students.stream().map(student->new StudentDto(Math.toIntExact(student.getId()),student.getName(),student.getName())).toList();
        return studentDtoList;
    }
}
