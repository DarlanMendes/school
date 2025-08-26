package com.example.school.service;

import java.util.stream.Collectors;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.school.dto.PaginationDTO;
import com.example.school.dto.classroom.ClassroomDTO;
import com.example.school.dto.classroom.ClassroomReqDTO;
import com.example.school.entities.Classroom;
import com.example.school.repository.ClassroomRepository;

@Service
public class ClassroomService {
    @Autowired
    private ClassroomRepository classroomRepository;

    public PaginationDTO<ClassroomDTO> getAllClassroom(int page, int size) {
        List<ClassroomDTO> classrooms = classroomRepository.findPage(page, size).stream().map(this::toDTO)
                .collect(Collectors.toList());
        long total = classroomRepository.countAll();
        return new PaginationDTO<ClassroomDTO>(page, size, (int) total, classrooms);
    }

    public ClassroomDTO toDTO(Classroom classroom) {
        return new ClassroomDTO(classroom.getId(), classroom.getName());
    }

    public ClassroomDTO create(ClassroomReqDTO classroom){
        Classroom newClassroom = new Classroom();
        newClassroom.setName(classroom.getName());
        Classroom classroomSaved = classroomRepository.save(newClassroom);
        return toDTO(classroomSaved);
    }
}
