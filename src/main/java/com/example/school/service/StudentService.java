package com.example.school.service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.school.dto.PaginationDTO;
import com.example.school.dto.classroom.ClassroomDTO;
import com.example.school.dto.student.StudentDTO;
import com.example.school.dto.student.StudentReqDTO;
import com.example.school.entities.Classroom;
import com.example.school.entities.Student;
import com.example.school.repository.ClassroomRepository;
import com.example.school.repository.StudentRepository;

@Service
public class StudentService {
    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private ClassroomRepository classroomRepository;

    public PaginationDTO<StudentDTO> getStudents(int page, int size) {
        List<StudentDTO> studentsList = studentRepository.findPage(page, size).stream()
                .map(student -> new StudentDTO(student)).collect(Collectors.toList());

        return new PaginationDTO<StudentDTO>(page, size, (int) studentRepository.countAll(), studentsList);

    }


    public StudentDTO create(StudentReqDTO student) {
        Classroom classroom = this.getClassroomById(student.getClassroomId());
        Student newStudent = new Student(student, classroom);
        Student studentSaved = studentRepository.save(newStudent);
        return new StudentDTO(studentSaved);
    }

    public Classroom getClassroomById(UUID id) {
        return this.classroomRepository.findById(id).orElse(null);
    }

    public StudentDTO update(String id, StudentReqDTO student) {
        studentRepository.findById(UUID.fromString(id)).orElseThrow(() -> new RuntimeException("Student not found"));
        Classroom classroom = this.getClassroomById(student.getClassroomId());
        Student updatedStudent = new Student(student, classroom);
        StudentDTO savedStudent = new StudentDTO(updatedStudent);
        return savedStudent;
    }
}
