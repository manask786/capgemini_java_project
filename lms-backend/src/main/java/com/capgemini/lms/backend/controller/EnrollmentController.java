package com.capgemini.lms.backend.controller;

import com.capgemini.lms.backend.entity.Enrollment;
import com.capgemini.lms.backend.service.EnrollmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/enrollments")
public class EnrollmentController {

    @Autowired
    private EnrollmentService enrollmentService;

    @PostMapping("/{courseId}")
    public Enrollment enroll(Authentication authentication,
                             @PathVariable Long courseId) {

        String email = authentication.getName();
        return enrollmentService.enrollStudent(email, courseId);
    }

    @GetMapping("/my")
    public List<Enrollment> getMyEnrollments(Authentication authentication) {

        String email = authentication.getName();
        return enrollmentService.getStudentEnrollments(email);
    }

    @GetMapping("/all")
    public List<Enrollment> getAllEnrollments() {
        return enrollmentService.getAllEnrollments();
    }
}