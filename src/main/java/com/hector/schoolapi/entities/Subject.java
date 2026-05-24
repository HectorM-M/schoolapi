package com.hector.schoolapi.entities;

import jakarta.persistence.*;

import lombok.*;

@Entity
@Table(name = "subjects")

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class Subject {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;

    private String name;

    private String code;

    private Integer credits;
}

