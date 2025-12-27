package com.examly.springapp.service;

import java.util.List;

import com.examly.springapp.model.Course;

public interface CourseService {

    Course addCourse(Course course);
    List<Course> getAllCourses();
    Course getCourseById(long id);
    Course updateCourse(long id, Course course);

    List<Course> getCoursesByInstructor(long instructorId);
    List<Course> getCoursesByLevel(String level);
}
