package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.util.IdGenerator;

import java.util.ArrayList;
import java.util.List;

public class CourseService {

    private final List<Course> courses = new ArrayList<>();

    public Course addCourse(String description, int durationInWeeks, boolean active) {
        int courseId = IdGenerator.getNextCourseId();
        Course course = new Course(courseId, description, durationInWeeks, active);
        courses.add(course);
        return course;
    }

    public List<Course> listCourses() {
        return courses;
    }

    public Course findCourseById(int courseId) {
        for (Course course : courses) {
            if (course.getId() == courseId) {
                return course;
            }
        }
        throw new EntityNotFoundException("Course with ID " + courseId + " not found.");
    }

    public void activateCourse(int courseId) {
        Course course = findCourseById(courseId);
        course.setActive(true);
    }

    public void  deActivateCourse(int courseId) {
        Course course = findCourseById(courseId);
        course.setActive(false);
    }
}
