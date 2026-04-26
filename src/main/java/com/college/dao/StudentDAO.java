package com.college.dao;

import com.college.entity.Student;
import java.util.List;

/**
 * StudentDAO Interface
 * Defines all CRUD operations for the Student entity.
 * Programming to an interface keeps the main class decoupled from implementation.
 */
public interface StudentDAO {

    /**
     * Persist a new Student record to the database.
     * @param student the Student object to insert
     */
    void insertStudent(Student student);

    /**
     * Fetch every Student row from the database.
     * @return List of all Student objects
     */
    List<Student> getAllStudents();

    /**
     * Fetch a single Student by primary key.
     * @param id the student's ID
     * @return Student object, or null if not found
     */
    Student getStudentById(int id);

    /**
     * Merge (update) an existing Student record.
     * @param student the Student with updated fields
     */
    void updateStudent(Student student);

    /**
     * Delete a Student record by primary key.
     * @param id the student's ID to delete
     */
    void deleteStudent(int id);
}
