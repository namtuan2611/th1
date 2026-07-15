package com.example.demo.service;

import com.example.demo.dto.Course1DTO;
import com.example.demo.dto.CourseDTO;
import com.example.demo.dto.CourseRequestDTO;
import com.example.demo.entity.Course;
import com.example.demo.entity.Instructor;
import com.example.demo.repository.CourseRepo;
import com.example.demo.repository.InstructorRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
public class CourseService {
    @Autowired
    public CourseRepo courseRepo;
    @Autowired
    public InstructorService instructorService;
    public List<CourseDTO> getAllCourse(){
        List<Course> listcourse = courseRepo.findAll();
        List<CourseDTO> listcourseDto = new ArrayList<>();
        for(Course course : listcourse){
            CourseDTO courseDTO = new CourseDTO();
            Instructor ins = instructorService.findInstructorById(course.getInstructorId());
            courseDTO.setCourseId(course.getId());
            courseDTO.setCourseName(course.getCourseName());
            courseDTO.setStatus(course.getStatus());
            courseDTO.setPrice(course.getPrice());
            courseDTO.setCategory(course.getCategory());
            courseDTO.setInstructorName(ins.getInstructorName());
            listcourseDto.add(courseDTO);
        }
        return listcourseDto;
    }
    public Course addCourse(CourseRequestDTO request) {
        Course course = new Course();
        course.setCourseName(request.getCourseName());
        course.setCategory(request.getCategory());
        course.setPrice(request.getPrice());
        course.setDuration(request.getDuration());
        course.setLevel(request.getLevel());
        course.setImageUrl(request.getImageUrl());
        course.setDescription(request.getDescription());
        course.setInstructorId(request.getInstructorId());
        course.setStatus(request.getStatus());
        course.setCreatedAt(java.time.LocalDateTime.now());
        return courseRepo.save(course);
    }
    public Course updateCourse(int id, CourseRequestDTO request) {
        Course course = courseRepo.findById(id).orElse(null);
        if (course != null) {
            course.setCourseName(request.getCourseName());
            course.setCategory(request.getCategory());
            course.setPrice(request.getPrice());
            course.setDuration(request.getDuration());
            course.setLevel(request.getLevel());
            course.setImageUrl(request.getImageUrl());
            course.setDescription(request.getDescription());
            course.setInstructorId(request.getInstructorId());
            course.setStatus(request.getStatus());
            return courseRepo.save(course);
        }
        return null;
    }
    public boolean deleteCourse(int id) {
        if (courseRepo.existsById(id)) {
            courseRepo.deleteById(id);
            return true;
        }
        return false;
    }
    public List<CourseDTO> searchCourses(String keyword) {
        List<Course> listcourse = courseRepo.findByCourseNameContainingIgnoreCase(keyword);
        List<CourseDTO> listcourseDto = new ArrayList<>();
        for(Course course : listcourse){
            CourseDTO courseDTO = new CourseDTO();
            Instructor ins = instructorService.findInstructorById(course.getInstructorId());
            courseDTO.setCourseId(course.getId());
            courseDTO.setCourseName(course.getCourseName());
            courseDTO.setStatus(course.getStatus());
            courseDTO.setPrice(course.getPrice());
            courseDTO.setCategory(course.getCategory());
            courseDTO.setInstructorName(ins.getInstructorName());
            listcourseDto.add(courseDTO);
        }
        return listcourseDto;
    }

}
