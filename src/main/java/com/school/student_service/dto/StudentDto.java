package com.school.student_service.dto;

import com.school.student_service.model.Gender;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class StudentDto {

    private Long id;

    private String admissionNo;

    private String firstName;

    private String lastName;

    private String email;

    private String phone;

    private Gender gender;

    private LocalDate dateOfBirth;

    private LocalDate admissionDate;

    private Long classId;

    private Boolean isActive;

}