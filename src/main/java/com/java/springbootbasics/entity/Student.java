package com.java.springbootbasics.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Column;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Getter
@Setter
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(nullable = false, unique = true, length = 150)
    private String email;

    @Column(length = 15)
    private String phoneNumber;

    private LocalDate dateOfBirth;

    @Column(length = 100)
    private String course;

    private Integer age;

    @Column(length = 50)
    private String gender;

    @Column(length = 255)
    private String address;

    private LocalDate admissionDate;

    private Boolean active;
}
