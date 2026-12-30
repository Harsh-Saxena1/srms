package com.harsh.srms.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Student {

    private final String rollNo;
    private final String name;
    private final String course;
    private final Contact contact;
    private final List<Subject> subjects = new ArrayList<>();

    public Student(String rollNo, String name, String course, Contact contact) {
        if (rollNo == null || rollNo.isBlank()) {
            throw new IllegalArgumentException("Roll number cannot be empty");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }
        if (course == null || course.isBlank()) {
            throw new IllegalArgumentException("Course cannot be empty");
        }
        if (contact == null) {
            throw new IllegalArgumentException("Contact cannot be null");
        }
        this.rollNo = rollNo.trim();
        this.name = name.trim();
        this.course = course.trim();
        this.contact = contact;
    }

    public void addSubject(Subject subject) {
        if (subject == null) {
            throw new IllegalArgumentException("Subject cannot be null");
        }
        subjects.add(subject);
    }

    public List<Subject> getSubjects() {
        return List.copyOf(subjects);
    }

    public String getRollNo() {
        return rollNo;
    }

    public String getName() {
        return name;
    }

    public String getCourse() {
        return course;
    }

    public Contact getContact() {
        return contact;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Student)) {
            return false;
        }
        Student other = (Student) o;
        return rollNo.equals(other.rollNo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(rollNo);
    }

    @Override
    public String toString() {
        return "Roll No: " + rollNo
                + ", Name: " + name
                + ", Course: " + course
                + ", " + contact
                + ", Subjects: " + subjects;
    }
}