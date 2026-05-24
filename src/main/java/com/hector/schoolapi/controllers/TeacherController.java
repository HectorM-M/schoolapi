package com.hector.schoolapi.controllers;

import com.hector.schoolapi.entities.Teacher;

import com.hector.schoolapi.services.TeacherService;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/teachers")
@RequiredArgsConstructor

public class TeacherController {

    private final TeacherService teacherService;

    @PostMapping
    public Teacher createTeacher(
            @RequestBody Teacher teacher
    ) {

        return teacherService.createTeacher(teacher);
    }

    @GetMapping
    public List<Teacher> getAllTeachers() {

        return teacherService.getAllTeachers();
    }

    @PutMapping("/{id}")
    public Teacher updateTeacher(
            @PathVariable Long id,
            @RequestBody Teacher teacher
    ) {

        return teacherService.updateTeacher(
                id,
                teacher
        );
    }

    @DeleteMapping("/{id}")
    public void deleteTeacher(
            @PathVariable Long id
    ) {

        teacherService.deleteTeacher(id);
    }
}