package com.example.session04_1.dto;

public class CourseResponse {

    private Long id;
    private String title;
    private String status;
    private String instructorName;

    public CourseResponse() {
    }

    public CourseResponse(Long id, String title, String status, String instructorName) {
        this.id = id;
        this.title = title;
        this.status = status;
        this.instructorName = instructorName;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getInstructorName() {
        return instructorName;
    }

    public void setInstructorName(String instructorName) {
        this.instructorName = instructorName;
    }
}