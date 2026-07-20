package org.example.coursemanagement.repositories;

import org.example.coursemanagement.models.Enrollment;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class EnrollmentRepository {

    private final List<Enrollment> enrollments = new ArrayList<>();

    public EnrollmentRepository(){

        enrollments.add(new Enrollment(
                1,
                "An",
                1));

        enrollments.add(new Enrollment(
                2,
                "Binh",
                2));

    }

    public List<Enrollment> findAll(){
        return enrollments;
    }

}