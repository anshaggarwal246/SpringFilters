package com.example.SpringFilters.service;

import com.example.SpringFilters.dto.Student;
import com.example.SpringFilters.dto.StudentResponseDTO;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    public StudentResponseDTO createStudent(Student student){

        StudentResponseDTO studentResponseDTO = new StudentResponseDTO();

        studentResponseDTO.setName(student.getName());
        studentResponseDTO.setMessage("saved");

        return studentResponseDTO;
//        System.out.println("created");
//        System.out.println(student.getEmail());
//        System.out.println(student.getName());

//        //for testing the
//        try{
//            Thread.sleep(2000);
//        }
//        catch (Exception e){}
    }
}
