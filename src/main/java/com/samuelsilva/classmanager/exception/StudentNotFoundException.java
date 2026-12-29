package com.samuelsilva.classmanager.exception;

import com.samuelsilva.classmanager.entity.StudentEntity;

import java.util.UUID;

public class StudentNotFoundException extends RuntimeException {
    public StudentNotFoundException(UUID id) {
        super("Student with id " + id + " not found");
    }

    public StudentNotFoundException(String registrationNumber) {
        super("Student with registration number " + registrationNumber + " not found");
    }
}
