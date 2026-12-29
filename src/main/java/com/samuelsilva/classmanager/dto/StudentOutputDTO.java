package com.samuelsilva.classmanager.dto;

import com.samuelsilva.classmanager.model.Student;

import java.util.UUID;

public record StudentOutputDTO(
        UUID id,
        String fullName,
        String email,
        String registrationNumber) {
    public static StudentOutputDTO from(Student student) {
        return new StudentOutputDTO(
                student.getId(),
                student.getFullName(),
                student.getEmail(),
                student.getRegistrationNumber());
    }
}
