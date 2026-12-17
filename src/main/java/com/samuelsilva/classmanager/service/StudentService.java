package com.samuelsilva.classmanager.service;

import com.samuelsilva.classmanager.dto.StudentInputDTO;
import com.samuelsilva.classmanager.dto.StudentOutputDTO;
import com.samuelsilva.classmanager.dto.StudentUpdateDTO;

public interface StudentService {
    Iterable<StudentOutputDTO> findAll();
    StudentOutputDTO findById(Long id);
    // TODO: StudentOutputDTO findByRegistrationNumber(String registrationNumber);
    StudentOutputDTO create(StudentInputDTO studentInputDTO);
    StudentOutputDTO update(Long id, StudentUpdateDTO input);
    void deleteById(Long id);
}
