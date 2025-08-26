package com.example.school.dto.student;

import java.util.UUID;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class StudentReqDTO {
    private String name;
    private String email;
    private String phone;
    private UUID classroomId;
}
