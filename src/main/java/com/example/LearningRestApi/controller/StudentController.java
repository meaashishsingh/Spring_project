package com.example.LearningRestApi.controller;


import com.example.LearningRestApi.dto.StudentDto;
import com.example.LearningRestApi.entity.Student;
import com.example.LearningRestApi.repository.StudentRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class StudentController {
    /*@GetMapping("/student")
    public StudentDto getStudent(){
        return new StudentDto(1,"ankit","skfm");
    }*/

    private final StudentRepository studentRepository;

    public StudentController(StudentRepository studentRepository){
        this.studentRepository=studentRepository;
    }
@GetMapping("/student")
    public List<Student> getStudent(){
        return studentRepository.findAll();
    }
    @GetMapping("/student/{id}")
    public  StudentDto getStudentById(){
        return new StudentDto(1,"ankit","skfm");
    }

}
