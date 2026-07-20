package org.example.coursemanagement.repository;

import org.example.coursemanagement.model.Instructor;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class InstructorRepository {

    private final List<Instructor> instructors = new ArrayList<>();

    public InstructorRepository() {
        instructors.add(new Instructor(
                1L,
                "Nguyễn Văn An",
                "an.nguyen@gmail.com"
        ));

        instructors.add(new Instructor(
                2L,
                "Trần Thị Bình",
                "binh.tran@gmail.com"
        ));

        instructors.add(new Instructor(
                3L,
                "Lê Minh Cường",
                "cuong.le@gmail.com"
        ));
    }

    public List<Instructor> findAll() {
        return instructors;
    }
}