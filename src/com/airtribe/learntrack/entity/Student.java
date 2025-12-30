package com.airtribe.learntrack.entity;

public class Student extends Person {
    private String batch;
    private boolean active;

    // Parameterized Constructor
    public Student(int id, String firstName, String lastName, String email, String batch) {
        super(id, firstName, lastName, email); // Calling parent constructor
        this.batch = batch;
        this.active = true;
    }

    // Constructor Overloading (Student without email)
    public Student(int id, String firstName, String lastName, String batch) {
        super(id, firstName, lastName, "N/A");
        this.batch = batch;
        this.active = true;
    }

    @Override
    public String getDisplayName() {
        return "[Student] " + super.getDisplayName() + " (Batch: " + batch + ")";
    }

    // Getters and Setters
    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
}
