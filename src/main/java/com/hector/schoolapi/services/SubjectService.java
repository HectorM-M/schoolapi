package com.hector.schoolapi.services;

import com.hector.schoolapi.entities.Subject;

import com.hector.schoolapi.repositories.SubjectRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor

public class SubjectService {

    private final SubjectRepository subjectRepository;

    public Subject createSubject(
            Subject subject
    ) {

        return subjectRepository.save(subject);
    }

    public List<Subject> getAllSubjects() {

        return subjectRepository.findAll();
    }

    public Subject updateSubject(
            Long id,
            Subject updatedSubject
    ) {

        Subject subject =
                subjectRepository.findById(id)
                        .orElseThrow();

        subject.setName(updatedSubject.getName());

        subject.setCode(updatedSubject.getCode());

        subject.setCredits(
                updatedSubject.getCredits()
        );

        return subjectRepository.save(subject);
    }

    public void deleteSubject(Long id) {

        subjectRepository.deleteById(id);
    }
}
