package org.example.coursemanagement.repositories;

import org.example.coursemanagement.models.Course;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class CourseRepository {

    private final List<Course> courses = new ArrayList<>();

    public CourseRepository(){

        courses.add(new Course(
                1,
                "Java",
                "OPEN",
                1));

        courses.add(new Course(
                2,
                "Spring Boot",
                "OPEN",
                2));

    }

    public List<Course> findAll(){
        return courses;
    }

    public Course findById(int id) {
        return courses.stream()
                .filter(i -> i.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public Course create(Course course) {
        courses.add(course);
        return course;
    }

    public Course update(int id, Course course) {

        Course old = findById(id);

        if (old == null)
            return null;

        old.setStatus(course.getStatus());
        old.setTitle(course.getTitle());
        old.setInstructorId(course.getInstructorId());

        return old;
    }

    public Course deleteById(int id) {

        Course old = findById(id);

        if (old != null)
            courses.remove(old);

        return old;
    }

}