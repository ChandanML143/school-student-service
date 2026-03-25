package com.school.student_service.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class StudentResourceNotFoundException extends RuntimeException {
    public StudentResourceNotFoundException(String message) {
        super(message);
    }
}
