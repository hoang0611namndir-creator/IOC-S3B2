package org.example.coursemanagement.services;

import org.example.coursemanagement.models.Course;
import org.example.coursemanagement.repositories.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {

    private final CourseRepository repository;

    @Autowired
    public CourseService(CourseRepository repository) {
        this.repository = repository;
    }

    public List<Course> findAll() {
        return repository.findAll();
    }
    public Course getCourseById(int id) {
        return repository.findById(id);
    }

    public Course createCourse(Course instructor) {
        return repository.create(instructor);
    }

    public Course updateCourse(int id, Course instructor) {
        return repository.update(id, instructor);
    }

    public Course deleteCourseById(int id) {
        return repository.deleteById(id);
    }


}