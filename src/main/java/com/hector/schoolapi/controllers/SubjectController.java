package com.hector.schoolapi.controllers;

import com.hector.schoolapi.entities.Subject;

import com.hector.schoolapi.services.SubjectService;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/subjects")
@RequiredArgsConstructor

public class SubjectController {

    private final SubjectService subjectService;

    @PostMapping
    public Subject createSubject(
            @RequestBody Subject subject
    ) {

        return subjectService.createSubject(subject);
    }

    @GetMapping
    public List<Subject> getAllSubjects() {

        return subjectService.getAllSubjects();
    }

    @PutMapping("/{id}")
    public Subject updateSubject(
            @PathVariable Long id,
            @RequestBody Subject subject
    ) {

        return subjectService.updateSubject(
                id,
                subject
        );
    }

    @DeleteMapping("/{id}")
    public void deleteSubject(
            @PathVariable Long id
    ) {

        subjectService.deleteSubject(id);
    }
}
