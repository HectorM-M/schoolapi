package com.hector.schoolapi.entities;

import jakarta.persistence.*;

import lombok.*;

@Entity
@Table(name = "teachers")

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class Teacher {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;

    private String name;

    private String email;

    private String specialty;
}
