package com.example.demo.controller;
import com.example.demo.dto.Course1DTO;
import com.example.demo.dto.CourseDTO;
import com.example.demo.dto.CourseRequestDTO;
import com.example.demo.entity.Course;
import com.example.demo.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/courses")
public class CourseController {
    @Autowired
    private CourseService courseService ;
    @GetMapping
    public ResponseEntity<List<CourseDTO>> getAll() {
        return ResponseEntity.ok(courseService.getAllCourse());
    }
//    @GetMapping("/{id}")
//    public ResponseEntity<Course1DTO> getDetail(@PathVariable int id){
//        return ResponseEntity.ok(courseService.getDetails(id));
//    }
    @PostMapping
        public ResponseEntity<Course> addCourse(@RequestBody CourseRequestDTO requestDTO) {
        Course savedCourse = courseService.addCourse(requestDTO);
        return ResponseEntity.ok(savedCourse);
    }
    @PutMapping("/{id}")
    public ResponseEntity<Course> updateCourse(@PathVariable int id, @RequestBody CourseRequestDTO requestDTO) {
        Course updatedCourse = courseService.updateCourse(id, requestDTO);
        if (updatedCourse != null) {
            return ResponseEntity.ok(updatedCourse);
        }
        return ResponseEntity.status(404).body(null);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCourse(@PathVariable int id) {
        boolean isDeleted = courseService.deleteCourse(id);
        if (isDeleted) {
            return ResponseEntity.ok("Xóa thành công khóa học có ID: " + id);
        }
        return ResponseEntity.status(404).body("Không tìm thấy khóa học có ID: " + id);
    }
    @GetMapping("/search")
    public ResponseEntity<List<CourseDTO>> searchCourses(@RequestParam("keyword") String keyword) {
        List<CourseDTO> search = courseService.searchCourses(keyword);
        return ResponseEntity.ok(search);
    }
}
