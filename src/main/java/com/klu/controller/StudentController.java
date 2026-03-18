package com.klu.controller;

import com.klu.exception.InvalidInputException;
import com.klu.exception.StudentNotFoundException;
import com.klu.model.Student;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/student")
public class StudentController {

    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable String id) {
        int studentId;

        try {
            studentId = Integer.parseInt(id);
        } catch (NumberFormatException e) {
            throw new InvalidInputException("Invalid input: Student ID must be a number");
        }

        if (studentId <= 0) {
            throw new InvalidInputException("Invalid input: Student ID must be greater than 0");
        }

        if (studentId == 1) {
            return new Student(1, "Himasri", "CSE");
        } else if (studentId == 2) {
            return new Student(2, "Rahul", "ECE");
        } else if (studentId == 3) {
            return new Student(3, "Anjali", "IT");
        } else {
            throw new StudentNotFoundException("Student not found with ID: " + studentId);
        }
    }
}