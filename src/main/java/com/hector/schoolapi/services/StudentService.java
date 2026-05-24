package com.hector.schoolapi.services;

import com.hector.schoolapi.entities.Student;

import com.hector.schoolapi.repositories.StudentRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor

public class StudentService {

    private final StudentRepository studentRepository;

    public Student createStudent(
            Student student
    ) {

        return studentRepository.save(student);
    }

    public List<Student> getAllStudents() {

        return studentRepository.findAll();
    }

    public Student updateStudent(
            Long id,
            Student updatedStudent
    ) {

        Student student =
                studentRepository.findById(id)
                        .orElseThrow();

        student.setName(updatedStudent.getName());

        student.setEmail(updatedStudent.getEmail());

        student.setCareer(updatedStudent.getCareer());

        return studentRepository.save(student);
    }

    public void deleteStudent(Long id) {

        studentRepository.deleteById(id);
    }
}
