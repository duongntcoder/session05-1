package com.example.session04_1.controller;

import com.example.session04_1.dto.InstructorCreateRequest;
import com.example.session04_1.response.ApiResponse;
import com.example.session04_1.service.InstructorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/instructors")
public class InstructorController {

    private final InstructorService instructorService;

    public InstructorController(InstructorService instructorService) {
        this.instructorService = instructorService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Void>> create(
            @RequestBody InstructorCreateRequest request) {

        instructorService.createInstructor(request);

        ApiResponse<Void> response =
                new ApiResponse<>(true,
                        "Instructor created successfully",
                        null);

        return ResponseEntity.ok(response);
    }
}