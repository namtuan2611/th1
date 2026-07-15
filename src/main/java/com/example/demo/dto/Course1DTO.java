package com.example.demo.dto;

public class Course1DTO {
    private int courseId;
    private String courseName;
    private String category;
    private int price;
    private String status;
    private int instructorId;
    private String instructorName;
    private String email;
    private String phone;

    public Course1DTO(int courseId, String courseName, String category, int price, String status, int instructorId, String instructorName, String email, String phone) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.category = category;
        this.price = price;
        this.status = status;
        this.instructorId = instructorId;
        this.instructorName = instructorName;
        this.email = email;
        this.phone = phone;
    }
    public Course1DTO(){}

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

    public int getInstructorId() {
        return instructorId;
    }

    public void setInstructorId(int instructorId) {
        this.instructorId = instructorId;
    }

    public String getInstructorName() {
        return instructorName;
    }

    public void setInstructorName(String instructorName) {
        this.instructorName = instructorName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
}
