package com.samuelsilva.classmanager.dto;

import com.samuelsilva.classmanager.model.Student;

public record StudentOutputDTO(
        Long id,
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
