package com.samuelsilva.classmanager.controller;

import com.samuelsilva.classmanager.dto.StudentInputDTO;
import com.samuelsilva.classmanager.dto.StudentOutputDTO;
import com.samuelsilva.classmanager.dto.StudentUpdateDTO;
import com.samuelsilva.classmanager.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.UUID;

@RestController
@RequestMapping("/students")
public class StudentController {
    @Autowired
    private StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping
    public ResponseEntity<Iterable<StudentOutputDTO>> findAll() {
        return ResponseEntity.ok(studentService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<StudentOutputDTO> findById(@PathVariable UUID id) {
        return ResponseEntity.ok(studentService.findById(id));
    }

    @GetMapping("/registration/{registrationNumber}")
    public ResponseEntity<StudentOutputDTO> findByRegistrationNumber(@PathVariable String registrationNumber) {
        return ResponseEntity.ok(studentService.findByRegistrationNumber(registrationNumber));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<StudentOutputDTO> save(@RequestBody @Valid StudentInputDTO input) {
        StudentOutputDTO output = studentService.create(input);
        URI location =  ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(output.id())
                .toUri();
        return ResponseEntity.created(location).body(output);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<StudentOutputDTO> update(@PathVariable UUID id, @RequestBody StudentUpdateDTO input) {
        StudentOutputDTO updatedStudent = studentService.update(id, input);
        return ResponseEntity.ok(updatedStudent);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        studentService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
