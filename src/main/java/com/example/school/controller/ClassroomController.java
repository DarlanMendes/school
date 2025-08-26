package com.example.school.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.school.dto.PaginationDTO;
import com.example.school.dto.classroom.ClassroomDTO;
import com.example.school.dto.classroom.ClassroomReqDTO;
import com.example.school.service.ClassroomService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@Controller
@RequestMapping("/classrooms")
public class ClassroomController {

    @Autowired
    private ClassroomService classroomService;

    @GetMapping()
    public ResponseEntity<PaginationDTO<ClassroomDTO>> getClassrooms(@RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.status(HttpStatus.OK).body(classroomService.getAllClassroom(page, size));
    }

    @PostMapping()
    public ResponseEntity<ClassroomDTO> create(@RequestBody ClassroomReqDTO classroom) {
       return  ResponseEntity.status(HttpStatus.CREATED).body(classroomService.create(classroom));
    }
    
}
