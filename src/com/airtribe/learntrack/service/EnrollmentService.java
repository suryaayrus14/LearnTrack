package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.enums.EnrollmentStatus;
import com.airtribe.learntrack.exception.DuplicateEnrollmentException;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InactiveEntityException;
import com.airtribe.learntrack.util.IdGenerator;

import java.util.ArrayList;
import java.util.List;

public class EnrollmentService {
    private final List<Enrollment> enrollments = new ArrayList<>();
    private final StudentService studentService;
    private final CourseService courseService;

    public EnrollmentService(StudentService studentService, CourseService courseService) {
        this.studentService = studentService;
        this.courseService = courseService;
    }

    public Enrollment enrollStudent(int studentId, int courseId, String enrollmentDate){
        Student student = studentService.findStudentById(studentId);

        if (!student.isActive()) {
           throw new InactiveEntityException("Student with ID " + studentId + " is not active and cannot be enrolled.");
        }

        Course course = courseService.findCourseById(courseId);

        if (!course.isActive()) {
            throw new InactiveEntityException("Course with ID " + courseId + " is not active and cannot be enrolled.");
        }

        if (isAlreadyEnrolled(studentId, courseId)) {
            throw new DuplicateEnrollmentException("Student with ID " + studentId + " is already enrolled in course with ID " + courseId);
        }

        Enrollment enrollment = new Enrollment(
                IdGenerator.getNextEnrollmentId(),
                studentId,
                courseId,
                enrollmentDate,
                EnrollmentStatus.ACTIVE
        );

        enrollments.add(enrollment);
        return enrollment;

    }

    public List<Enrollment> listEnrollments() {
        return enrollments;
    }

    public Enrollment findEnrollmentById(int enrollmentId) {
        for (Enrollment enrollment : enrollments) {
            if (enrollment.getId() == enrollmentId) {
                return enrollment;
            }
        }
        throw new EntityNotFoundException("Enrollment with ID " + enrollmentId + " not found.");
    }

    public List<Enrollment> getEnrollmentsByStudentId(int studentId) {
        List<Enrollment> enrolledList = new ArrayList<>();
        for (Enrollment enrollment : enrollments) {
            if (enrollment.getStudentId() == studentId) {
                enrolledList.add(enrollment);
            }
        }
        return enrolledList;
    }

    public void updateEnrollmentStatus(int enrollmentId, EnrollmentStatus status){
        Enrollment enrollment = findEnrollmentById(enrollmentId);
        enrollment.setStatus(status);
    }


//helper method to check if a student is already enrolled in a course
    private boolean isAlreadyEnrolled(int studentId, int courseId) {
        for (Enrollment enrollment : enrollments) {
            if (enrollment.getStudentId() == studentId &&
                    enrollment.getCourseId() == courseId && enrollment.getStatus() != EnrollmentStatus.CANCELLED) {
                return true;
            }
        }
        return false;
    }
}
