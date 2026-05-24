package com.hector.schoolapi.repositories;

import com.hector.schoolapi.entities.Subject;

import org.springframework.data.jpa.repository.JpaRepository;

public interface SubjectRepository
        extends JpaRepository<Subject, Long> {
}
