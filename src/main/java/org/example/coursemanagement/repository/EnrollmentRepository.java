package org.example.coursemanagement.repository;

import org.example.coursemanagement.model.Enrollment;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class EnrollmentRepository {

    private final List<Enrollment> enrollments = new ArrayList<>();

    public EnrollmentRepository() {
        enrollments.add(new Enrollment(
                1L,
                "Phạm Minh Hoàng",
                1L
        ));

        enrollments.add(new Enrollment(
                2L,
                "Nguyễn Thùy Linh",
                2L
        ));

        enrollments.add(new Enrollment(
                3L,
                "Trần Quốc Nam",
                1L
        ));
    }

    public List<Enrollment> findAll() {
        return enrollments;
    }
}
