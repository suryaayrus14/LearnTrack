package com.airtribe.learntrack.entity;

/**
 Represents a student in the LearnTrack system.
 Extends Person by adding student-specific information such as batch and active status.
 */
public class Student extends Person {

    private int batch;
    private boolean active;

    public Student(int id, String firstName, String lastName, String email, int batch, boolean active) {
        super(id, firstName, lastName, email);
        this.batch = batch;
        this.active = active;
    }
//Constructor Overloading: A constructor that takes all the fields except email
    public Student(int id ,String firstName, String lastName, int batch,boolean active) {
        super(id, firstName, lastName, null);
        this.batch = batch;
        this.active = active;
    }


    public int getBatch() {
        return batch;
    }

    public void setBatch(int batch) {
        this.batch = batch;
    }

    public boolean isActive() {
        return active;
    }


    public void setActive(boolean active) {
        this.active = active;
    }

    @Override
    public String getDisplayName() {
        return super.getDisplayName() + " (Batch " + batch + ")";
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + getId() +
                ", name='" + getDisplayName() + '\'' +
                ", email='" + getEmail() + '\'' +
                ", batch=" + batch +
                ", active=" + active +
                '}';
    }
}
