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
    public Enrollment findById(int id) {
        return enrollments.stream()
                .filter(i -> i.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public Enrollment create(Enrollment enrollment) {
        enrollments.add(enrollment);
        return enrollment;
    }

    public Enrollment update(int id, Enrollment enrollment) {

        Enrollment old = findById(id);

        if (old == null)
            return null;

        old.setStudentName(enrollment.getStudentName());
        old.setCourseId(enrollment.getCourseId());

        return old;
    }

    public Enrollment deleteById(int id) {

        Enrollment old = findById(id);

        if (old != null)
            enrollments.remove(old);

        return old;
    }

}