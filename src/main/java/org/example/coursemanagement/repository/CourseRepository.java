package org.example.coursemanagement.repository;

import org.example.coursemanagement.model.Course;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class CourseRepository {

    private final List<Course> courses = new ArrayList<>();

    public CourseRepository() {
        courses.add(new Course(
                1L,
                "Spring Boot cơ bản",
                "OPEN",
                1L
        ));

        courses.add(new Course(
                2L,
                "Java hướng đối tượng",
                "OPEN",
                2L
        ));

        courses.add(new Course(
                3L,
                "RESTful API",
                "CLOSED",
                1L
        ));
    }

    public List<Course> findAll() {
        return courses;
    }
}