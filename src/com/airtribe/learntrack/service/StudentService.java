package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.util.IdGenerator;

import java.util.ArrayList;
import java.util.List;

public class StudentService {
    private final List<Student> students = new ArrayList<>();
    public Student addStudent(String firstName, String lastName, String email,int batch,boolean active) {
        int id =  IdGenerator.getNextStudentId();
        Student student = new Student(id, firstName, lastName, email,batch,active);
        students.add(student);
        return student;
    }

    public Student addStudent(String firstName, String lastName,int batch,boolean active) {
        int id =  IdGenerator.getNextStudentId();
        Student student = new Student(id, firstName, lastName,batch,active);
        students.add(student);
        return student;
    }

    public List<Student> listStudents() {
        return students;
    }

    public Student findStudentById(int id) {
        for (Student student : students) {
            if (student.getId() == id) {
                return student;
            }
        }
        throw new EntityNotFoundException("Student with ID " + id + " not found.");
    }
    public void deactivateStudent(int id){
        Student student = findStudentById(id);
        student.setActive(false);
    }

    public void updateStudent(int id,String firstName, String lastName, String email,int batch) {
        Student existingStudent = findStudentById(id);
            existingStudent.setFirstName(firstName);
            existingStudent.setLastName(lastName);
            existingStudent.setEmail(email);
            existingStudent.setBatch(batch);

    }
}
