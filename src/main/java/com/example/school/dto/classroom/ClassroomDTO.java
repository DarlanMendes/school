package com.example.school.dto.classroom;

import java.util.UUID;

import com.example.school.entities.Student;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ClassroomDTO {
    private UUID id;
    private String name;

    public ClassroomDTO(UUID id, String name) {
        this.id = id;
        this.name = name;
    }

    public ClassroomDTO() {
    }

    public ClassroomDTO(Student student) {
        this.id = student.getClassroom().getId();
        this.name = student.getClassroom().getName();
    }
}
