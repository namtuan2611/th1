package com.example.demo.repository;

import com.example.demo.entity.Course;
import org.hibernate.boot.models.JpaAnnotations;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CourseRepo extends JpaRepository<Course,Integer> {
    List<Course> findByCourseNameContainingIgnoreCase(String keyword);
}
