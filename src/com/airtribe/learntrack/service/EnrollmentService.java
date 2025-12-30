package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import java.util.ArrayList;
import java.util.List;

public class EnrollmentService {
    private List<Enrollment> enrollments = new ArrayList<>();

    // We pass StudentService here so we can check if IDs are valid
    public void enroll(int studentId, int courseId, StudentService sService) {
        try {
            sService.findStudentById(studentId); // Check if student exists
            // (Assuming you've built CourseService) cService.findCourseById(courseId);

            Enrollment e = new Enrollment(1, studentId, courseId);
            enrollments.add(e);
            System.out.println("Enrollment Successful!");
        } catch (EntityNotFoundException e) {
            System.out.println("Enrollment Failed: " + e.getMessage());
        }
    }

}
