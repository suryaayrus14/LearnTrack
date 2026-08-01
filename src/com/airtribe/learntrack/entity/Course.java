package com.airtribe.learntrack.entity;
/**
 * Represents a course offered in the LearnTrack system.
 * Stores course information such as course ID, name, instructor, and duration.
 */
public class Course {

    private int id;

    private String description;

    private int durationInWeeks;

    private boolean active;


    public Course(int id, String description, int durationInWeeks, boolean active) {
        this.id = id;
        this.description = description;
        this.durationInWeeks = durationInWeeks;
        this.active = active;
    }

    public int getId() {
        return id;
    }

    @Override
    public String toString() {
        return "Course{" +
                "id=" + id +
                ", description='" + description + '\'' +
                ", durationInWeeks=" + durationInWeeks +
                ", active=" + active +
                '}';
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getDurationInWeeks() {
        return durationInWeeks;
    }

    public void setDurationInWeeks(int durationInWeeks) {
        this.durationInWeeks = durationInWeeks;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }
}
