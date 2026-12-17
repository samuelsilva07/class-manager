package com.samuelsilva.classmanager.dto;

import java.util.Optional;

public record StudentUpdateDTO (
        Optional<String> fullName,
        Optional<String> email,
        Optional<String> registrationNumber) {
}
