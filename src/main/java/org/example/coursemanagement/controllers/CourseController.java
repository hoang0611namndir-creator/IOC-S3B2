package org.example.coursemanagement.controllers;

import org.example.coursemanagement.models.Course;
import org.example.coursemanagement.services.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class CourseController {

    private final CourseService service;

    @Autowired
    public CourseController(CourseService service) {
        this.service = service;
    }
    @GetMapping
    public ResponseEntity<List<Course>> getAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Course> getById(@PathVariable int id) {

        Course course = service.getCourseById(id);

        if (course == null)
            return ResponseEntity.notFound().build();

        return ResponseEntity.ok(course);
    }

    @PostMapping
    public ResponseEntity<Course> create(
            @RequestBody Course course) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.createCourse(course));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Course> update(
            @PathVariable int id,
            @RequestBody Course instructor) {

        Course updated =
                service.updateCourse(id, instructor);

        if (updated == null)
            return ResponseEntity.notFound().build();

        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable int id) {

        Course deleted =
                service.deleteCourseById(id);

        if (deleted == null)
            return ResponseEntity.notFound().build();

        return ResponseEntity.noContent().build();
    }

}