package org.example.coursemanagement.controller;

import org.example.coursemanagement.model.Instructor;
import org.example.coursemanagement.service.InstructorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

@Controller
public class InstructorController {

    private final InstructorService instructorService;

    @Autowired
    public InstructorController(
            InstructorService instructorService
    ) {
        this.instructorService = instructorService;
    }

    @GetMapping("/instructors")
    @ResponseBody
    public List<Instructor> getAllInstructors() {
        return instructorService.findAllInstructors();
    }
}
