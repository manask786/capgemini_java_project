package com.capgemini.lms.backend.service;

import com.capgemini.lms.backend.entity.Course;
import com.capgemini.lms.backend.entity.Enrollment;
import com.capgemini.lms.backend.entity.User;
import com.capgemini.lms.backend.repository.CourseRepository;
import com.capgemini.lms.backend.repository.EnrollmentRepository;
import com.capgemini.lms.backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EnrollmentService {

    @Autowired
    private EnrollmentRepository enrollmentRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CourseRepository courseRepository;

    public Enrollment enrollStudent(String email, Long courseId) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        Enrollment enrollment = new Enrollment();
        enrollment.setUser(user);
        enrollment.setCourse(course);

        return enrollmentRepository.save(enrollment);
    }

    public List<Enrollment> getStudentEnrollments(String email) {
        return enrollmentRepository.findByUserEmail(email);
    }

    public List<Enrollment> getAllEnrollments() {
        return enrollmentRepository.findAll();
    }
}