package com.samuelsilva.classmanager.model;

import java.util.Optional;
import java.util.UUID;

public interface StudentRepository {
    Iterable<Student> findAll();
    Optional<Student> findById(UUID id);
    Optional<Student> findByRegistrationNumber(String registrationNumber);
    Student save(Student student);
    boolean existsById(UUID id);
    boolean existsByRegistrationNumber(String registrationNumber);
    void deleteById(UUID id);
}
