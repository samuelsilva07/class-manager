package com.samuelsilva.classmanager.model.impl;

import com.samuelsilva.classmanager.dao.StudentDAO;
import com.samuelsilva.classmanager.entity.StudentMapper;
import com.samuelsilva.classmanager.model.Student;
import com.samuelsilva.classmanager.model.StudentRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;
import java.util.stream.StreamSupport;

@Repository
public class StudentRepositoryImpl implements StudentRepository {
    private final StudentDAO studentDAO;

    public StudentRepositoryImpl(StudentDAO studentDAO) {
        this.studentDAO = studentDAO;
    }

    @Override
    public Iterable<Student> findAll() {
        var iterable = studentDAO.findAll();
        return StreamSupport.stream(iterable.spliterator(), false)
                .map(StudentMapper::map)
                .toList();
    }

    @Override
    public Optional<Student> findById(UUID id) {
        var entity = studentDAO.findById(id);
        return StudentMapper.map(entity);
    }

    @Override
    public Optional<Student> findByRegistrationNumber(String registrationNumber) {
        var entity = studentDAO.findByRegistrationNumber(registrationNumber);
        return StudentMapper.map(entity);
    }

    @Override
    public Student save(Student student) {
        var entity = studentDAO.save(StudentMapper.map(student));
        return StudentMapper.map(entity);
    }

    @Override
    public boolean existsById(UUID id) {
        return studentDAO.existsById(id);
    }

    @Override
    public boolean existsByRegistrationNumber(String registrationNumber) {
        return studentDAO.existsByRegistrationNumber(registrationNumber);
    }

    @Override
    public void deleteById(UUID id) {
        studentDAO.deleteById(id);
    }
}
