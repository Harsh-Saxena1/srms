package com.harsh.srms.model;

public class Subject {

    private final String name;
    private final int marks;

    public Subject(String name, int marks) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Subject name cannot be empty");
        }
        if (marks < 0 || marks > 100) {
            throw new IllegalArgumentException("Marks must be between 0 and 100, got: " + marks);
        }
        this.name = name.trim();
        this.marks = marks;
    }

    public String getName() {
        return name;
    }

    public int getMarks() {
        return marks;
    }

    @Override
    public String toString() {
        return name + ": " + marks;
    }
}