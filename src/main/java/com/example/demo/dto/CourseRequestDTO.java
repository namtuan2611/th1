package com.example.demo.dto;

public class CourseRequestDTO {
    private String courseName;
    private String category;
    private int price;
    private Integer duration;
    private String level;
    private String imageUrl;
    private String description;
    private Integer instructorId;
    private String status;


    public String getCourseName() { return courseName; }
    public void setCourseName(String courseName) { this.courseName = courseName; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public int getPrice() { return price; }
    public void setPrice(int price) { this.price = price; }

    public int getDuration() { return duration; }
    public void setDuration(int duration) { this.duration = duration; }

    public String getLevel() { return level; }
    public void setLevel(String level) { this.level = level; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Integer getInstructorId() { return instructorId; }
    public void setInstructorId(Integer instructorId) { this.instructorId = instructorId; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public CourseRequestDTO(String courseName, String category, int price, int duration, String level, String imageUrl, String description, int instructorId, String status) {
        this.courseName = courseName;
        this.category = category;
        this.price = price;
        this.duration = duration;
        this.level = level;
        this.imageUrl = imageUrl;
        this.description = description;
        this.instructorId = instructorId;
        this.status = status;
    }
    public CourseRequestDTO(){}
}
