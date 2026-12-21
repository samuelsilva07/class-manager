package com.samuelsilva.classmanager.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.util.Optional;

@Entity
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Student{
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    @NonNull
    protected String fullName;
    @Email
    @NonNull
    protected String email;
    @NotNull
    @NotBlank
    private String registrationNumber;  // TODO: definir formato da matrícula

    public Student(String fullName, String email, String registrationNumber) {
        this.fullName = fullName;
        this.email = email;
        this.registrationNumber = registrationNumber;
    }

    public void update(Optional<String> fullName, Optional<String> email, Optional<String> registrationNumber) {
        fullName.ifPresent(this::setFullName);
        email.ifPresent(this::setEmail);
        registrationNumber.ifPresent(this::setRegistrationNumber);
    }

    // TODO: private boolean checkRegistrationNumber(String registrationNumber) {}
}
