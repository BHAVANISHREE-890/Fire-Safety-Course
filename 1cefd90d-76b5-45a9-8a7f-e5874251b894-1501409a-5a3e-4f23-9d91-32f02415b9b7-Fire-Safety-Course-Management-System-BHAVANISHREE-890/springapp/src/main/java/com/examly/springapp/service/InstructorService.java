package com.examly.springapp.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.examly.springapp.model.Instructor;

public interface InstructorService {

    Instructor addInstructor(Instructor instructor);
    List<Instructor> getAllInstructors();
    Instructor getInstructorById(long id);
    Instructor updateInstructor(long id, Instructor instructor);
    void deleteInstructor(long id);

    Page<Instructor> getAllInstructors(Pageable pageable);
    List<Instructor> getInstructorsBySpecialization(String specialization);
}
