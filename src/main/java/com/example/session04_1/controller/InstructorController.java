package com.example.session04_1.controller;

import com.example.session04_1.dto.InstructorCreateRequest;
import com.example.session04_1.entity.Instructor;
import com.example.session04_1.service.InstructorService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/instructors")
public class InstructorController {

    private final InstructorService instructorService;

    public InstructorController(InstructorService instructorService) {
        this.instructorService = instructorService;
    }

    @GetMapping
    public List<Instructor> getAll() {
        return instructorService.findAllInstructors();
    }

    @GetMapping("/{id}")
    public Instructor getById(@PathVariable Long id) {
        return instructorService.findInstructorById(id);
    }

    @PostMapping
    public Instructor create(@RequestBody InstructorCreateRequest request) {
        return instructorService.createInstructor(request);
    }
}