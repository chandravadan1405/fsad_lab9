package com.example.demo.controller;

import org.springframework.web.bind.annotation.*;
import com.example.demo.exception.ResourceNotFoundException;

@RestController
@RequestMapping("/students")
public class StudentController {

    @GetMapping("/{id}")
    public String getStudent(@PathVariable int id) {

        if (id != 1) {
            throw new ResourceNotFoundException("Student not found with id " + id);
        }

        return "Student Found";
    }
}