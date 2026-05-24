package com.hector.schoolapi.controllers;

import com.hector.schoolapi.entities.Student;

import com.hector.schoolapi.services.StudentService;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
@RequiredArgsConstructor

public class StudentController {

    private final StudentService studentService;

    @PostMapping
    public Student createStudent(
            @RequestBody Student student
    ) {

        return studentService.createStudent(student);
    }

    @GetMapping
    public List<Student> getAllStudents() {

        return studentService.getAllStudents();
    }

    @PutMapping("/{id}")
    public Student updateStudent(
            @PathVariable Long id,
            @RequestBody Student student
    ) {

        return studentService.updateStudent(
                id,
                student
        );
    }

    @DeleteMapping("/{id}")
    public void deleteStudent(
            @PathVariable Long id
    ) {

        studentService.deleteStudent(id);
    }
}