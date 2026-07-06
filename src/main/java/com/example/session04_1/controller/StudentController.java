package com.example.session04_1.controller;

import com.example.session04_1.dto.StudentCreateRequest;
import com.example.session04_1.response.ApiResponse;
import com.example.session04_1.service.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Void>> create(
            @RequestBody StudentCreateRequest request) {

        studentService.createStudent(request);

        ApiResponse<Void> response =
                new ApiResponse<>(true,
                        "Student created successfully",
                        null);

        return ResponseEntity.ok(response);
    }
}