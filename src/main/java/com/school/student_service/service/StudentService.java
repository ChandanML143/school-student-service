package com.school.student_service.service;

import com.school.student_service.model.Student;
import java.util.List;

public interface StudentService {

    List<Student> getAllStudents();

    Student getStudentById(Long id);

    Student saveStudent(Student student);

    String removeStudent(Long id);
}
