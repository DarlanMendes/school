package com.example.school.dto.student;

import com.example.school.dto.classroom.ClassroomDTO;
import com.example.school.entities.Student;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class StudentDTO {
    private String id;
    private String name;
    private String email;
    private String phone;
    private ClassroomDTO classroom;

    public StudentDTO(Student student, ClassroomDTO classroom) {
        this.id = student.getId().toString();
        this.name = student.getName();
        this.email = student.getEmail();
        this.phone = student.getPhone();
        this.classroom = classroom;
    }

    public StudentDTO(Student student) {
        this.id = student.getId().toString();
        this.name = student.getName();
        this.email = student.getEmail();
        this.phone = student.getPhone();
        this.classroom = new ClassroomDTO(student);
    }
}
