package com.samuelsilva.classmanager.service;

import com.samuelsilva.classmanager.dto.StudentInputDTO;
import com.samuelsilva.classmanager.dto.StudentOutputDTO;
import com.samuelsilva.classmanager.dto.StudentUpdateDTO;

import java.util.UUID;

public interface StudentService {
    Iterable<StudentOutputDTO> findAll();
    StudentOutputDTO findById(UUID id);
    StudentOutputDTO findByRegistrationNumber(String registrationNumber);
    StudentOutputDTO create(StudentInputDTO studentInputDTO);
    StudentOutputDTO update(UUID id, StudentUpdateDTO input);
    void deleteById(UUID id);
}
