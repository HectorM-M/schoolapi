package com.hector.schoolapi.repositories;

import com.hector.schoolapi.entities.Teacher;

import org.springframework.data.jpa.repository.JpaRepository;

public interface TeacherRepository
        extends JpaRepository<Teacher, Long> {
}
