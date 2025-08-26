package com.example.school.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.school.dto.PaginationDTO;
import com.example.school.dto.student.StudentDTO;
import com.example.school.dto.student.StudentReqDTO;
import com.example.school.service.StudentService;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;


@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @GetMapping()
    public ResponseEntity<PaginationDTO<StudentDTO>> getAllStudents(@RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        PaginationDTO<StudentDTO> studentsPaginated = studentService.getStudents(page, size);
        return ResponseEntity.status(HttpStatus.OK).body(studentsPaginated);
    }

    @PostMapping()
    public ResponseEntity<StudentDTO> createStudent(@RequestBody StudentReqDTO student) {
        StudentDTO created = studentService.create(student);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("{id}")
    public ResponseEntity<StudentDTO> update(@PathVariable String id, @RequestBody StudentReqDTO student) {
        StudentDTO updated = studentService.update(id, student);
        return ResponseEntity.status(HttpStatus.OK).body(updated);
    }
}
