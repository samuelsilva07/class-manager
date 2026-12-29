package com.samuelsilva.classmanager.model;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.util.Assert;

import java.util.Optional;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Student{
    private UUID id;
    private String fullName;
    private String email;
    private String registrationNumber;  // TODO: definir formato da matrícula

    public Student(UUID id, String fullName, String email, String registrationNumber) {
        this.id = id;

        Assert.notNull(fullName, "Name must not be null");
        this.fullName = fullName;

        Assert.notNull(email, "Email must not be null");
        this.email = email;

        Assert.notNull(registrationNumber, "Registration number must not be null");
        this.registrationNumber = registrationNumber;
    }

    public Student(String fullName, String email, String registrationNumber) {
        this(null, fullName, email, registrationNumber);
    }

    public void update(Optional<String> fullName, Optional<String> email, Optional<String> registrationNumber) {
        fullName.ifPresent(this::setFullName);
        email.ifPresent(this::setEmail);
        registrationNumber.ifPresent(this::setRegistrationNumber);
    }

    // TODO: private boolean checkRegistrationNumber(String registrationNumber) {}
}
