//package com.example.LearningRestApi.controller;
//
//
//import com.example.LearningRestApi.dto.StudentDto;
//import com.example.LearningRestApi.entity.Student;
//import com.example.LearningRestApi.repository.StudentRepository;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//import java.util.List;
//
//@RestController
//public class StudentController {
//    /*@GetMapping("/student")
//    public StudentDto getStudent(){
//        return new StudentDto(1,"ankit","skfm");
//    }*/
//
//    private final StudentRepository studentRepository;
//
//    public StudentController(StudentRepository studentRepository){
//        this.studentRepository=studentRepository;
//    }
//@GetMapping("/student")
////    public List<Student> getStudent(){
//public List<Student> getStudent(){
//        return studentRepository.findAll();
//    }
//    @GetMapping("/student/{id}")
//    public  StudentDto getStudentById(){
//        return new StudentDto(1L,"ankit","skfm");
//    }
//
//}
package com.example.LearningRestApi.controller;

import org.springframework.http.HttpStatus;
import com.example.LearningRestApi.dto.AddStudentRequestDto;
import com.example.LearningRestApi.dto.StudentDto;
import com.example.LearningRestApi.entity.Student;
import com.example.LearningRestApi.repository.StudentRepository;
import com.example.LearningRestApi.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.util.List;
import java.util.Map;
import java.util.Objects;

@RestController
public class StudentController {
    /*@GetMapping("/student")
    public StudentDto getStudent(){
        return new StudentDto(1,"ankit","skfm");
    }*/

    private final StudentService studentService;

    public StudentController(StudentService studentService){
        this.studentService=studentService;
    }
    @GetMapping("/students")
//    public List<Student> getStudent(){
    public ResponseEntity<List<StudentDto>> getStudent(){
        return ResponseEntity.ok(studentService.getAllStudents());
    }
    @GetMapping("/students/{id}")
    public  ResponseEntity<StudentDto>  getStudentById(@PathVariable Long id){

        return  ResponseEntity.ok(studentService.getStudentById(id));
    }



    @PostMapping("/students")
    public ResponseEntity<StudentDto> createNewStudent(@RequestBody AddStudentRequestDto addStudentRequestDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(studentService.createdNewStudent(addStudentRequestDto));
    }
    @DeleteMapping("/students/{id}")
    public ResponseEntity<Void>  deleteAStudent(@PathVariable Long id){
        studentService.deleteStudentById(id);
        return ResponseEntity.noContent().build();
    }
// if i need change a particular row then use putmapping
    @PutMapping("/students/{id}")
    public ResponseEntity<StudentDto> updateStudent(@PathVariable Long id,@RequestBody AddStudentRequestDto addStudentRequestDto){
        return ResponseEntity.ok(studentService.updateStudent(id,addStudentRequestDto));
    }
    @PatchMapping("students/{id}")
    public ResponseEntity<StudentDto> updatePartialStudent(@PathVariable Long id, @RequestBody Map<String,Object> updates){
        return ResponseEntity.ok(studentService.updatePartialStudent(id,updates));
    }

    // if i need change a particular row then use patchmapping

}

