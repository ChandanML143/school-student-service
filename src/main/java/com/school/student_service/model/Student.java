package com.school.student_service.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor
@Entity
@Table(name="students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="admission_no", unique = true)
    private String admissionNo;

    @Column(name="first_name")
    private String firstName;

    @Column(name="last_name")
    private String lastName;

    private String email;

    private String phone;

    @Enumerated(EnumType.STRING)
    private Gender gender;

    @Column(name="date_of_birth")
    private LocalDate dateOfBirth;

    @Column(name="admission_date")
    private LocalDate admissionDate;

    @Column(name = "class_id")
    private Long classId;

    @Column(name = "is_active")
    private Boolean isActive = true;

}