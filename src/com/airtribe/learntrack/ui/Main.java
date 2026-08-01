package com.airtribe.learntrack.ui;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.DuplicateEnrollmentException;
import com.airtribe.learntrack.exception.InactiveEntityException;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.service.CourseService;
import com.airtribe.learntrack.service.EnrollmentService;
import com.airtribe.learntrack.service.StudentService;
import com.airtribe.learntrack.enums.EnrollmentStatus;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        StudentService studentService = new StudentService();
        CourseService courseService = new CourseService();
        EnrollmentService enrollmentService = new EnrollmentService(studentService, courseService);

        boolean running = true;

        while (running) {

            System.out.println("\n========== LearnTrack ==========");
            System.out.println("1. Student Management");
            System.out.println("2. Course Management");
            System.out.println("3. Enrollment Management");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            int choice = readInt(sc);

            switch (choice) {

                case 1:
                    studentMenu(sc, studentService);
                    break;

                case 2:
                    courseMenu(sc, courseService);
                    break;

                case 3:
                    enrollmentMenu(sc, enrollmentService);
                    break;

                case 4:
                    running = false;
                    System.out.println("Thank you for using LearnTrack!");
                    break;

                default:
                    System.out.println("Invalid Choice.");
            }
        }

        sc.close();
    }

    public static void studentMenu(Scanner sc, StudentService studentService) {

        boolean studentMenu = true;

        while (studentMenu) {

            System.out.println("\n--------- Student Management Menu ---------");
            System.out.println("1. Add new Student");
            System.out.println("2. View all Students");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Update Student");
            System.out.println("5. Deactivate Student");
            System.out.println("6. Back to Main Menu");
            System.out.print("Enter your choice: ");

            int studentChoice = readInt(sc);

            switch (studentChoice) {

                case 1:
                    // Add new Student
                    System.out.println("Enter First Name:");
                    String firstName = sc.next();
                    System.out.println("Enter Last Name:");
                    String lastName = sc.next();
                    System.out.println("Enter Email:");
                    String email = sc.next();
                    System.out.println("Enter Batch:");
                    int batch = readInt(sc);
                    Student student = studentService.addStudent(firstName, lastName, email, batch, true);
                    System.out.println("Student added successfully!");
                    System.out.println("Student ID: " + student.getId());
                    System.out.println("Student Name: " + student.getDisplayName());
                    break;
                case 2:
                    // View all Students
                    System.out.println("List of Students:");
                    List<Student> students = studentService.listStudents();
                   if(students.isEmpty()){
                       System.out.println("No Students Found.");
                       }
                   else{
                       for (Student stud : students) {
                           System.out.println(stud);
                       }
                   }
                    break;
                case 3:
                    // Search Student by ID
                    System.out.println("Enter Student ID to search:");
                    int searchId = readInt(sc);
                    try{
                        Student foundStudent = studentService.findStudentById(searchId);
                        System.out.println(foundStudent);
                    }catch (EntityNotFoundException e){
                        System.out.println(e.getMessage());
                    }
                    break;
                case 4:
                    // Update Student
                    System.out.println("Enter Student ID to update:");
                    int updateId = readInt(sc);
                    try{
                    Student studentToUpdate = studentService.findStudentById(updateId);
                        System.out.println("Enter new First Name (current: " + studentToUpdate.getFirstName() + "):");
                        String newFirstName = sc.next();
                        System.out.println("Enter new Last Name (current: " + studentToUpdate.getLastName() + "):");
                        String newLastName = sc.next();
                        System.out.println("Enter new Email (current: " + studentToUpdate.getEmail() + "):");
                        String newEmail = sc.next();
                        System.out.println("Enter new Batch (current: " + studentToUpdate.getBatch() + "):");
                        int newBatch = readInt(sc);

                        studentService.updateStudent(
                                updateId,
                                newFirstName,
                                newLastName,
                                newEmail,
                                newBatch
                        );
                        System.out.println("Student updated successfully!");
                    }catch (EntityNotFoundException e){
                        System.out.println(e.getMessage());
                    }
                    break;
                case 5:
                    // Deactivate a Student
                    System.out.println("Enter Student ID to deactivate:");
                    int deactivateId = readInt(sc);
                    try {
                        studentService.deactivateStudent(deactivateId);
                        System.out.println("Student Deactivated");
                    }catch (EntityNotFoundException e){
                        System.out.println(e.getMessage());
                    }
                    break;

                case 6:
                    studentMenu = false;
                    System.out.println("Returning to Main Menu...");
                    break;

                default:
                    System.out.println("Invalid Choice.");
            }
        }
    }

    public static void courseMenu(Scanner sc, CourseService courseService) {

        boolean courseMenu = true;

        while (courseMenu) {

            System.out.println("\n--------- Course Management Menu ---------");
            System.out.println("1. Add new Course");
            System.out.println("2. View all Courses");
            System.out.println("3. Search Course by ID");
            System.out.println("4. Activate Course");
            System.out.println("5. Deactivate Course");
            System.out.println("6. Back to Main Menu");
            System.out.print("Enter your choice: ");

            int courseChoice = readInt(sc);

            switch (courseChoice) {

                case 1:
                    sc.nextLine();
                    System.out.println("Enter Course Description:");
                    String description = sc.nextLine();
                    System.out.println("Enter Course Duration in Weeks:");
                    int durationInWeeks = readInt(sc);
                    Course course = courseService.addCourse(description, durationInWeeks, true);
                    System.out.println("Course added successfully!");
                    System.out.println("Course ID: " + course.getId());
                    System.out.println("Course Description: " + course.getDescription());
                    break;
                case 2:
                    List<Course> courses = courseService.listCourses();
                    if (courses.isEmpty()) {
                        System.out.println("No Courses Found.");
                    } else {
                        System.out.println(("List of Courses:"));
                        for (Course courseEntity : courses) {
                            System.out.println(courseEntity);
                        }
                    }
                    break;
                case 3:
                    System.out.println("Enter Course ID to search:");
                    int searchCourseId = readInt(sc);
                    try {
                        Course foundCourse = courseService.findCourseById(searchCourseId);
                        System.out.println(foundCourse);
                    }catch (EntityNotFoundException e){
                        System.out.println(e.getMessage());
                    }
                    break;
                case 4:
                    System.out.println("Enter Course ID to activate:");
                    int activateCourseId = readInt(sc);
                    try {
                        courseService.activateCourse(activateCourseId);
                        System.out.println("Course Activated");
                    }catch (EntityNotFoundException e){
                        System.out.println(e.getMessage());
                    }
                    break;
                case 5:
                    System.out.println("Enter Course ID to deactivate:");
                    int deactivateCourseId = readInt(sc);
                    try{
                        courseService.deActivateCourse(deactivateCourseId);
                        System.out.println("Course Deactivated");
                    }catch(EntityNotFoundException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case 6:
                    courseMenu = false;
                    System.out.println("Returning to Main Menu...");
                    break;

                default:
                    System.out.println("Invalid Choice.");
            }
        }
    }

    public static void enrollmentMenu(Scanner sc, EnrollmentService enrollmentService) {
        boolean enrollmentMenu = true;

        while (enrollmentMenu) {

            System.out.println("\n--------- Enrollment Management Menu ---------");
            System.out.println("1. Enroll Student in Course");
            System.out.println("2. View all Enrollments");
            System.out.println("3. Search Enrollment by ID");
            System.out.println("4. Mark Enrollment as Completed/Cancelled");
            System.out.println("5. Back to Main Menu");
            System.out.print("Enter your choice: ");

            int enrollmentChoice = readInt(sc);

            switch (enrollmentChoice) {

                case 1:
                    // Enroll Student in Course
                    System.out.println("Enter Student ID:");
                    int studentId = readInt(sc);;
                    System.out.println("Enter Course ID:");
                    int courseId = readInt(sc);;
                    LocalDate enrollmentDate = LocalDate.now();
                    try {
                        enrollmentService.enrollStudent(studentId, courseId, String.valueOf(enrollmentDate));
                        System.out.println("Enrollment successful.");
                    } catch (EntityNotFoundException e) {
                        System.out.println(e.getMessage());
                    } catch (InactiveEntityException e) {
                        System.out.println(e.getMessage());
                    } catch (DuplicateEnrollmentException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 2:
                    // View all Enrollments
                    List<Enrollment> enrollments = enrollmentService.listEnrollments();
                    if (enrollments.isEmpty()) {
                        System.out.println("No Enrollments Found.");
                    } else {
                        System.out.println(("List of Enrollments:"));
                        for (Enrollment e : enrollments) {
                            System.out.println(e);
                        }
                    }
                    break;

                case 3:
                    // Search Enrollment by ID
                    System.out.println("Enter Enrollment ID to search:");
                    int searchEnrollmentId = readInt(sc);
                    try {
                        Enrollment foundEnrollment = enrollmentService.findEnrollmentById(searchEnrollmentId);
                        System.out.println(foundEnrollment);
                    }catch (EntityNotFoundException e){
                        System.out.println(e.getMessage());
                    }
                    break;

                case 4:
                    // Mark Enrollment as Completed
                    System.out.println("Enter Enrollment ID:");
                    int id = readInt(sc);

                    System.out.println("Enter Status (ACTIVE, COMPLETED, CANCELLED):");
                    String status = sc.next().toUpperCase();

                    try {
                        enrollmentService.updateEnrollmentStatus(id,EnrollmentStatus.valueOf(status));
                        System.out.println("Enrollment updated successfully!");
                    } catch (EntityNotFoundException e) {
                        System.out.println(e.getMessage());
                    } catch (IllegalArgumentException e) {
                        System.out.println("Invalid status. Please enter ACTIVE, COMPLETED, or CANCELLED.");
                    }
                    break;
                case 5:
                    enrollmentMenu = false;
                    System.out.println("Returning to Main Menu...");
                    break;
                default:
                    System.out.println("Invalid Choice.");
            }
        }
    }
    private static int readInt(Scanner sc) {
        while (true) {
            try {
                return Integer.parseInt(sc.next());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}

