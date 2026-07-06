package com.example.session04_1.controller;

import com.example.session04_1.dto.CourseCreateRequest;
import com.example.session04_1.dto.CourseUpdateRequest;
import com.example.session04_1.response.ApiResponse;
import com.example.session04_1.service.CourseService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/courses")
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Void>> create(
            @RequestBody CourseCreateRequest request) {

        courseService.createCourse(request);

        ApiResponse<Void> response =
                new ApiResponse<>(true,
                        "Course created successfully",
                        null);

        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> update(
            @PathVariable Long id,
            @RequestBody CourseUpdateRequest request) {

        courseService.updateCourse(id, request);

        ApiResponse<Void> response =
                new ApiResponse<>(true,
                        "Course updated successfully",
                        null);

        return ResponseEntity.ok(response);
    }
}