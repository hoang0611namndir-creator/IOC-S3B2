package org.example.coursemanagement.services;

import org.example.coursemanagement.models.Enrollment;
import org.example.coursemanagement.repositories.EnrollmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EnrollmentService {

    private final EnrollmentRepository repository;

    @Autowired
    public EnrollmentService(EnrollmentRepository repository) {
        this.repository = repository;
    }

    public List<Enrollment> findAll() {
        return repository.findAll();
    }
    public Enrollment getEnrollmentById(int id) {
        return repository.findById(id);
    }

    public Enrollment createEnrollment(Enrollment instructor) {
        return repository.create(instructor);
    }

    public Enrollment updateEnrollment(int id, Enrollment instructor) {
        return repository.update(id, instructor);
    }

    public Enrollment deleteEnrollmentById(int id) {
        return repository.deleteById(id);
    }


}