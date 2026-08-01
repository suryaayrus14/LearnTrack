package com.airtribe.learntrack.util;
/**
 * Utility class for generating unique IDs for students,courses and enrollment.
 * Maintains separate static counters and returns the next available ID.
 */
public class IdGenerator {
    private static int studentIdCounter = 1;
    private static int courseIdCounter = 100;
    private static int enrollmentIdCounter = 1000;

    private IdGenerator() {
        // Prevent instantiation
    }

    public static int getNextStudentId() {
        return studentIdCounter++;
    }

    public static int getNextCourseId() {
        return courseIdCounter++;
    }

    public static int getNextEnrollmentId() {
        return enrollmentIdCounter++;
    }
}
