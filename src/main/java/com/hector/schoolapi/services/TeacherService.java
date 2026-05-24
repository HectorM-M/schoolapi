package com.hector.schoolapi.services;

import com.hector.schoolapi.entities.Teacher;

import com.hector.schoolapi.repositories.TeacherRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor

public class TeacherService {

    private final TeacherRepository teacherRepository;

    public Teacher createTeacher(
            Teacher teacher
    ) {

        return teacherRepository.save(teacher);
    }

    public List<Teacher> getAllTeachers() {

        return teacherRepository.findAll();
    }

    public Teacher updateTeacher(
            Long id,
            Teacher updatedTeacher
    ) {

        Teacher teacher =
                teacherRepository.findById(id)
                        .orElseThrow();

        teacher.setName(updatedTeacher.getName());

        teacher.setEmail(updatedTeacher.getEmail());

        teacher.setSpecialty(
                updatedTeacher.getSpecialty()
        );

        return teacherRepository.save(teacher);
    }

    public void deleteTeacher(Long id) {

        teacherRepository.deleteById(id);
    }
}
