package com.samuelsilva.classmanager.entity;

import com.samuelsilva.classmanager.model.Student;

import java.util.Optional;

public class StudentMapper {
    public static Student map(StudentEntity entity) {
        return new Student(
                entity.getId(),
                entity.getFullName(),
                entity.getEmail(),
                entity.getRegistrationNumber()
        );
    }

    public static Optional<Student> map(Optional<StudentEntity> entity) {
        if (entity.isPresent()) return Optional.of(StudentMapper.map(entity.get()));
        else return Optional.empty();
    }

    public static StudentEntity map(Student student) {
        return new StudentEntity(
                student.getId(),
                student.getFullName(),
                student.getEmail(),
                student.getRegistrationNumber()
        );
    }
}
