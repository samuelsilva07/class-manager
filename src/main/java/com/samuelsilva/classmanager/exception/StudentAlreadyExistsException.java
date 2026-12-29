package com.samuelsilva.classmanager.exception;

public class StudentAlreadyExistsException extends RuntimeException {
    public StudentAlreadyExistsException(String registrationNumber) {
        super("Student with regstration number " + registrationNumber + " was already created");
    }
}
