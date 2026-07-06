package com.example.session04_1.controller;

import com.example.session04_1.dto.StudentEnrollmentRequest;
import com.example.session04_1.response.ApiResponse;
import com.example.session04_1.service.StudentEnrollmentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/students-enrollments")
public class StudentEnrollmentController {

    private final StudentEnrollmentService studentEnrollmentService;

    public StudentEnrollmentController(StudentEnrollmentService studentEnrollmentService) {
        this.studentEnrollmentService = studentEnrollmentService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Void>> enroll(
            @RequestBody StudentEnrollmentRequest request) {

        studentEnrollmentService.enrollStudent(
                request.getStudentId(),
                request.getCourseId());

        ApiResponse<Void> response =
                new ApiResponse<>(true,
                        "Student enrolled successfully",
                        null);

        return ResponseEntity.ok(response);
    }
}