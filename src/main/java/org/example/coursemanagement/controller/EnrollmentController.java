package org.example.coursemanagement.controller;

import org.example.coursemanagement.model.Enrollment;
import org.example.coursemanagement.service.EnrollmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

@Controller
public class EnrollmentController {

    private final EnrollmentService enrollmentService;

    @Autowired
    public EnrollmentController(
            EnrollmentService enrollmentService
    ) {
        this.enrollmentService = enrollmentService;
    }

    @GetMapping("/enrollments")
    @ResponseBody
    public List<Enrollment> getAllEnrollments() {
        return enrollmentService.findAllEnrollments();
    }
}