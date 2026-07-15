package com.example.demo.dto;

import java.time.LocalDateTime;

public class CourseDTO {
    private int courseId;
    private String courseName;
    private String category;
    private int price;
    private String status;
    private String instructorName;
    private String imageUrl;
    private String description;
    private LocalDateTime createdAt;
    private  int duration;
    private String level;

    public CourseDTO(int courseId, String courseName, String category, int price, String status, String instructorName, String imageUrl, String description, LocalDateTime createdAt, int duration, String level) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.category = category;
        this.price = price;
        this.status = status;
        this.instructorName = instructorName;
        this.imageUrl = imageUrl;
        this.description = description;
        this.createdAt = createdAt;
        this.duration = duration;
        this.level = level;
    }

    public CourseDTO(){}

    public int getCourseId() {
        return courseId;
    }

    public void setCourseId(int courseId) {
        this.courseId = courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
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

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {
        this.level = level;
    }
}
