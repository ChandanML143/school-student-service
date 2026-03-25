package com.school.student_service.service;

import com.school.student_service.exception.StudentResourceNotFoundException;
import com.school.student_service.model.Student;
import com.school.student_service.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;

    public StudentServiceImpl(StudentRepository studentRepository){
        this.studentRepository = studentRepository;
    }

    @Override
    public List<Student> getAllStudents() { return studentRepository.findByIsActiveTrue(); }

    @Override
    public Student getStudentById(Long id){
        return studentRepository.findById(id)
                .orElseThrow(() -> new StudentResourceNotFoundException("Student not found"));
    }

    @Override
    @Transactional
    public Student saveStudent(Student student){
        return studentRepository.save(student);
    }

    @Override
    @Transactional
    public String removeStudent(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() ->
                        new StudentResourceNotFoundException("Student not found with id: " + id)
                );
        student.setIsActive(false);
        studentRepository.save(student);
        return "Student removed successfully";
    }


}
