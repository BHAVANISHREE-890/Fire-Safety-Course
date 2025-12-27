package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.Instructor;
import com.examly.springapp.service.InstructorService;

@RestController
@RequestMapping("/api/instructors")
public class InstructorController {

    @Autowired
    private InstructorService instructorService;

    @PostMapping
    public ResponseEntity<?> addInstructor(@RequestBody(required = false) Instructor instructor) {
        if (instructor == null) {
            return ResponseEntity.badRequest().build();
        }
        return new ResponseEntity<>(instructorService.addInstructor(instructor), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<?> getAllInstructors() {
        List<Instructor> list = instructorService.getAllInstructors();
        if (list.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Instructor> getInstructorById(@PathVariable long id) {
        return ResponseEntity.ok(instructorService.getInstructorById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Instructor> updateInstructor(
            @PathVariable long id,
            @RequestBody Instructor instructor) {
        return ResponseEntity.ok(instructorService.updateInstructor(id, instructor));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteInstructor(@PathVariable long id) {
        instructorService.deleteInstructor(id);
        return ResponseEntity.noContent().build();
    }

    // ✅ Pagination (Day 9)
    @GetMapping("/page/{page}/{size}")
    public ResponseEntity<Page<Instructor>> getPagedInstructors(
            @PathVariable int page,
            @PathVariable int size) {

        Pageable pageable = PageRequest.of(page, size, Sort.by("instructorId"));
        return ResponseEntity.ok(instructorService.getAllInstructors(pageable));
    }

    // ✅ Specialization (Day 12)
    @GetMapping("/specialization/{specialization}")
    public ResponseEntity<?> getBySpecialization(@PathVariable String specialization) {

        List<Instructor> list =
                instructorService.getInstructorsBySpecialization(specialization);

        if (list.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No instructors found with specialization: " + specialization);
        }
        return ResponseEntity.ok(list);
    }
}
