package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.Course;
import com.examly.springapp.service.CourseService;

@RestController
@RequestMapping("/api/courses")
public class CourseController {

    @Autowired
    private CourseService courseService;

    @PostMapping
    public ResponseEntity<Course> addCourse(@RequestBody Course course) {
        return new ResponseEntity<>(courseService.addCourse(course), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Course>> getAllCourses() {
        return ResponseEntity.ok(courseService.getAllCourses());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Course> getCourseById(@PathVariable long id) {
        return ResponseEntity.ok(courseService.getCourseById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Course> updateCourse(
            @PathVariable long id,
            @RequestBody Course course) {
        return ResponseEntity.ok(courseService.updateCourse(id, course));
    }

    // ✅ Courses by Instructor
    @GetMapping("/instructor/{id}")
    public ResponseEntity<List<Course>> getByInstructor(@PathVariable long id) {
        return ResponseEntity.ok(courseService.getCoursesByInstructor(id));
    }

    // ✅ Courses by Level (Day 12)
    @GetMapping("/level/{level}")
    public ResponseEntity<?> getByLevel(@PathVariable String level) {

        List<Course> list = courseService.getCoursesByLevel(level);

        if (list.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT)
                    .body("No courses found at level: " + level);
        }
        return ResponseEntity.ok(list);
    }
}
