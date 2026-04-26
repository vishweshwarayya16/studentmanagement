package com.college.entity;

import jakarta.persistence.*;

/**
 * Student Entity Class
 * Mapped to 'students' table in MySQL database
 */
@Entity
@Table(name = "students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @Column(name = "email", unique = true, nullable = false, length = 150)
    private String email;

    @Column(name = "course", nullable = false, length = 100)
    private String course;

    // ─── Constructors ───────────────────────────────────────────────────────────

    public Student() {
        // Default constructor required by Hibernate
    }

    public Student(String name, String email, String course) {
        this.name   = name;
        this.email  = email;
        this.course = course;
    }

    // ─── Getters & Setters ───────────────────────────────────────────────────────

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    // ─── toString ────────────────────────────────────────────────────────────────

    @Override
    public String toString() {
        return String.format(
            "Student { id=%-3d | name=%-15s | email=%-30s | course=%s }",
            id, name, email, course
        );
    }
}
