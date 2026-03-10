package com.example.studentdemo.controller;

import java.util.*;

import org.springframework.web.bind.annotation.*;

import com.example.studentdemo.model.Student;
import com.example.studentdemo.exception.*;

@RestController
@RequestMapping("/student")
public class StudentController {

    private static Map<Integer, Student> students = new HashMap<>();

    static {
        students.put(1, new Student(1, "Aliya", "Computer Science"));
        students.put(2, new Student(2, "Sara", "AI"));
    }

    @GetMapping("/{id}")
    public Student getStudent(@PathVariable int id) {

        if (id <= 0) {
            throw new InvalidInputException("Student ID must be greater than 0");
        }

        Student student = students.get(id);

        if (student == null) {
            throw new StudentNotFoundException("Student not found with ID: " + id);
        }

        return student;
    }
}