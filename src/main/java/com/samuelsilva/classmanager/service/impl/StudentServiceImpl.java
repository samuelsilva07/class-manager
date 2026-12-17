package com.samuelsilva.classmanager.service.impl;

import com.samuelsilva.classmanager.dto.StudentInputDTO;
import com.samuelsilva.classmanager.dto.StudentOutputDTO;
import com.samuelsilva.classmanager.dto.StudentUpdateDTO;
import com.samuelsilva.classmanager.exception.StudentNotFoundException;
import com.samuelsilva.classmanager.model.Student;
import com.samuelsilva.classmanager.model.StudentRepository;
import com.samuelsilva.classmanager.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@Service
public class StudentServiceImpl implements StudentService {
    @Autowired
    private StudentRepository studentRepository;

    public StudentServiceImpl(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Override
    public Iterable<StudentOutputDTO> findAll() {
        Iterable<Student> students = studentRepository.findAll();
        return StreamSupport.stream(students.spliterator(), false)
                .map(StudentOutputDTO::from)
                .toList();
    }

    @Override
    public StudentOutputDTO findById(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(id));
        return StudentOutputDTO.from(student);
    }

    @Override
    public StudentOutputDTO create(StudentInputDTO input) {
        Student student = studentRepository.save(input.toEntity());
        return StudentOutputDTO.from(student);
    }

    @Override
    public StudentOutputDTO update(Long id, StudentUpdateDTO input) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(id));
        student.update(input.fullName(), input.email(), input.registrationNumber());
        Student updatedStudent = studentRepository.save(student);
        return StudentOutputDTO.from(updatedStudent);
    }

    @Override
    public void deleteById(Long id) {
        if (studentRepository.existsById(id)) {
            studentRepository.deleteById(id);
        } else {
            throw new StudentNotFoundException(id);
        }
    }
}
