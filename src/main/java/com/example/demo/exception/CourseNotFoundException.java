package com.example.demo.exception;

public class CourseNotFoundException extends RuntimeException {
    public CourseNotFoundException(int id){
        super("Khong tim thay"+id);
    }
    public CourseNotFoundException(String message){
        super(message);
    }

}
