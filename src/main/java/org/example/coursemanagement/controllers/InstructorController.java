package org.example.coursemanagement.controllers;

import org.example.coursemanagement.services.InstructorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

@Controller
public class InstructorController {

    private final InstructorService service;

    @Autowired
    public InstructorController(InstructorService service) {
        this.service = service;
    }

}