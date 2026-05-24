package com.hector.schoolapi.repositories;

import com.hector.schoolapi.entities.Student;

import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository
        extends JpaRepository<Student, Long> {
}