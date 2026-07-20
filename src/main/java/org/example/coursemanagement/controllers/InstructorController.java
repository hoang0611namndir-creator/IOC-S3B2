package org.example.coursemanagement.controllers;

import org.example.coursemanagement.models.Instructor;
import org.example.coursemanagement.services.InstructorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class InstructorController {

    private final InstructorService service;

    @Autowired
    public InstructorController(InstructorService service) {
        this.service = service;
    }
    @GetMapping
    public ResponseEntity<List<Instructor>> getAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Instructor> getById(@PathVariable int id) {

        Instructor instructor = service.getInstructorById(id);

        if (instructor == null)
            return ResponseEntity.notFound().build();

        return ResponseEntity.ok(instructor);
    }

    @PostMapping
    public ResponseEntity<Instructor> create(
            @RequestBody Instructor instructor) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.createInstructor(instructor));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Instructor> update(
            @PathVariable int id,
            @RequestBody Instructor instructor) {

        Instructor updated =
                service.updateInstructor(id, instructor);

        if (updated == null)
            return ResponseEntity.notFound().build();

        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable int id) {

        Instructor deleted =
                service.deleteInstructorById(id);

        if (deleted == null)
            return ResponseEntity.notFound().build();

        return ResponseEntity.noContent().build();
    }
}