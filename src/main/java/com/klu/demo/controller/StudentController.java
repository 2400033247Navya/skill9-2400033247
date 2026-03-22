package com.klu.demo.controller;

import com.klu.demo.entity.Student;
import com.klu.demo.exception.*;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/student")
public class StudentController {

    @GetMapping("/{id}")
    public Student getStudent(@PathVariable String id) {

        int studentId;

        try {
            studentId = Integer.parseInt(id);
        } catch (NumberFormatException e) {
            throw new InvalidInputException("Invalid ID format. Enter numbers only.");
        }

        if (studentId == 1) {
            return new Student(1, "Navya", "CSE");
        } else {
            throw new StudentNotFoundException("Student not found with ID: " + studentId);
        }
    }
}