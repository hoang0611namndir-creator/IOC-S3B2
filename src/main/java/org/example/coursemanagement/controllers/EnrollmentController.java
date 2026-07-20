package org.example.coursemanagement.controllers;

import org.example.coursemanagement.models.Enrollment;
import org.example.coursemanagement.services.EnrollmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class EnrollmentController {

    private final EnrollmentService service;

    @Autowired
    public EnrollmentController(EnrollmentService service) {
        this.service = service;
    }
    @GetMapping
    public ResponseEntity<List<Enrollment>> getAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Enrollment> getById(@PathVariable int id) {

       Enrollment  enrollment = service.getEnrollmentById(id);

        if (enrollment == null)
            return ResponseEntity.notFound().build();

        return ResponseEntity.ok(enrollment);
    }

    @PostMapping
    public ResponseEntity<Enrollment> create(
            @RequestBody Enrollment enrollment) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.createEnrollment(enrollment));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Enrollment> update(
            @PathVariable int id,
            @RequestBody Enrollment instructor) {

        Enrollment updated =
                service.updateEnrollment(id, instructor);

        if (updated == null)
            return ResponseEntity.notFound().build();

        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable int id) {

        Enrollment deleted =
                service.deleteEnrollmentById(id);

        if (deleted == null)
            return ResponseEntity.notFound().build();

        return ResponseEntity.noContent().build();
    }

}
