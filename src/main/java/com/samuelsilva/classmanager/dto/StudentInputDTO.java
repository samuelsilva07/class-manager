package com.samuelsilva.classmanager.dto;

import com.samuelsilva.classmanager.model.Student;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record StudentInputDTO (
        @NotBlank(message = "Full name is required")
        String fullName,

        @Email (message = "Invalid email")
        @NotBlank(message = "Email is required")
        String email,

        @NotBlank(message = "Registration number is required")
        String registrationNumber) {

    public Student toEntity() {
        return new Student(this.fullName, this.email, this.registrationNumber);
    }
}
