package org.example.coursemanagement.services;

import org.example.coursemanagement.models.Instructor;
import org.example.coursemanagement.repositories.InstructorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InstructorService {

    private final InstructorRepository repository;

    @Autowired
    public InstructorService(InstructorRepository repository) {
        this.repository = repository;
    }

    public List<Instructor> findAll() {
        return repository.findAll();
    }

}