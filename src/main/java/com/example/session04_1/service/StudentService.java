package com.example.session04_1.service;

import com.example.session04_1.dto.StudentCreateRequest;
import com.example.session04_1.entity.Student;
import com.example.session04_1.repository.StudentRepository;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student createStudent(StudentCreateRequest request) {

        Student student = new Student();
        student.setName(request.getName());
        student.setEmail(request.getEmail());

        return studentRepository.save(student);
    }

    public Student findStudentById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));
    }
}