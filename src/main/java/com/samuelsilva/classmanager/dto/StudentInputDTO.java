package com.samuelsilva.classmanager.dto;

import com.samuelsilva.classmanager.model.Student;

public record StudentInputDTO (
        String fullName,
        String email,
        String registrationNumber) {

    public Student toEntity() {
        return new Student(this.fullName, this.email, this.registrationNumber);
    }
}
