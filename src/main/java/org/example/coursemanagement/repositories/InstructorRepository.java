package org.example.coursemanagement.repositories;

import org.example.coursemanagement.models.Instructor;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class InstructorRepository {

    private final List<Instructor> instructors = new ArrayList<>();

    public InstructorRepository(){

        instructors.add(new Instructor(
                1,
                "Nguyen Van A",
                "a@gmail.com"));

        instructors.add(new Instructor(
                2,
                "Tran Thi B",
                "b@gmail.com"));

    }

    public List<Instructor> findAll(){
        return instructors;
    }

}