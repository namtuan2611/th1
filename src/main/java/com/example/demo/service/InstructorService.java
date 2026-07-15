package com.example.demo.service;

import com.example.demo.entity.Course;
import com.example.demo.entity.Instructor;
import com.example.demo.repository.CourseRepo;
import com.example.demo.repository.InstructorRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InstructorService {
    @Autowired
    private InstructorRepo  instructorRepo;
    public Instructor findInstructorById(int instructorId){
        return instructorRepo.findById(instructorId).orElse(null);
    }
}
