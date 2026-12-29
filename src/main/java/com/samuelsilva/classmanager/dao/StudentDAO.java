package com.samuelsilva.classmanager.dao;

import com.samuelsilva.classmanager.entity.StudentEntity;

import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;

import java.util.Optional;
import java.util.UUID;

public interface StudentDAO extends PagingAndSortingRepository<StudentEntity, UUID>, CrudRepository<StudentEntity, UUID> {
    Optional<StudentEntity> findByRegistrationNumber(@Param("registrationNumber") String registrationNumber);
    boolean existsByRegistrationNumber(@Param("registrationNumber") String registrationNumber);
}
