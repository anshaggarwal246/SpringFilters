package com.example.SpringFilters.controller;

import com.example.SpringFilters.dto.Student;
import com.example.SpringFilters.dto.StudentResponseDTO;
import com.example.SpringFilters.service.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/students")
public class StudentController {
    StudentService studentService;

    public StudentController(StudentService studentService){
        this.studentService = studentService;
    }

    @PostMapping
    public ResponseEntity<StudentResponseDTO> createStudent(@RequestBody Student student){
        StudentResponseDTO studentResponseDTO = studentService.createStudent(student);
        return ResponseEntity.ok(studentResponseDTO);
    }
}
