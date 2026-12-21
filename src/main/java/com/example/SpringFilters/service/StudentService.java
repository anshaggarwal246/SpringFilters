package com.example.SpringFilters.service;

import com.example.SpringFilters.dto.Student;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    public void createStudent(Student student){

        System.out.println("created");
        System.out.println(student.getEmail());
        System.out.println(student.getName());
    }
}
