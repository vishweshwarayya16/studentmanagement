package com.college.dao;

import com.college.entity.Student;
import com.college.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

/**
 * StudentDAOImpl
 * Concrete implementation of StudentDAO.
 * Each method opens its own Session and manages its own Transaction.
 *
 * Pattern used:
 *   try (Session session = factory.openSession()) {
 *       Transaction tx = session.beginTransaction();
 *       ... do work ...
 *       tx.commit();
 *   } catch (Exception e) {
 *       if (tx != null) tx.rollback();
 *   }
 */
public class StudentDAOImpl implements StudentDAO {

    private final SessionFactory factory = HibernateUtil.getSessionFactory();

    // ─────────────────────────────────────────────────────────────────────────────
    // CREATE
    // ─────────────────────────────────────────────────────────────────────────────

    /**
     * INSERT a new student row.
     * Hibernate uses session.persist() — object transitions to Managed state.
     */
    @Override
    public void insertStudent(Student student) {
        Transaction tx = null;
        try (Session session = factory.openSession()) {
            tx = session.beginTransaction();

            session.persist(student);   // INSERT INTO students ...

            tx.commit();
            System.out.println("✅  Inserted: " + student);

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            System.err.println("❌  Insert failed: " + e.getMessage());
            throw e;
        }
    }

    // ─────────────────────────────────────────────────────────────────────────────
    // READ — all
    // ─────────────────────────────────────────────────────────────────────────────

    /**
     * SELECT * FROM students
     * Uses HQL (Hibernate Query Language) — database-agnostic.
     */
    @Override
    public List<Student> getAllStudents() {
        try (Session session = factory.openSession()) {

            Query<Student> query = session.createQuery(
                "FROM Student ORDER BY id", Student.class
            );
            return query.getResultList();

        } catch (Exception e) {
            System.err.println("❌  Fetch all failed: " + e.getMessage());
            throw e;
        }
    }

    // ─────────────────────────────────────────────────────────────────────────────
    // READ — by ID
    // ─────────────────────────────────────────────────────────────────────────────

    /**
     * SELECT * FROM students WHERE id = ?
     * session.get() returns null if row does not exist (no exception).
     */
    @Override
    public Student getStudentById(int id) {
        try (Session session = factory.openSession()) {

            Student student = session.get(Student.class, id);
            if (student == null) {
                System.out.println("⚠️   No student found with ID: " + id);
            }
            return student;

        } catch (Exception e) {
            System.err.println("❌  Fetch by ID failed: " + e.getMessage());
            throw e;
        }
    }

    // ─────────────────────────────────────────────────────────────────────────────
    // UPDATE
    // ─────────────────────────────────────────────────────────────────────────────

    /**
     * UPDATE students SET ... WHERE id = ?
     * session.merge() re-attaches a detached object and issues an UPDATE.
     */
    @Override
    public void updateStudent(Student student) {
        Transaction tx = null;
        try (Session session = factory.openSession()) {
            tx = session.beginTransaction();

            session.merge(student);     // UPDATE students SET name=?, email=?, course=? WHERE id=?

            tx.commit();
            System.out.println("✅  Updated: " + student);

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            System.err.println("❌  Update failed: " + e.getMessage());
            throw e;
        }
    }

    // ─────────────────────────────────────────────────────────────────────────────
    // DELETE
    // ─────────────────────────────────────────────────────────────────────────────

    /**
     * DELETE FROM students WHERE id = ?
     * 1. Load the entity first (session.get) to get a Managed instance.
     * 2. session.remove() schedules a DELETE on tx.commit().
     */
    @Override
    public void deleteStudent(int id) {
        Transaction tx = null;
        try (Session session = factory.openSession()) {
            tx = session.beginTransaction();

            Student student = session.get(Student.class, id);

            if (student != null) {
                session.remove(student);    // DELETE FROM students WHERE id=?
                tx.commit();
                System.out.println("🗑️   Deleted student with ID: " + id);
            } else {
                tx.rollback();
                System.out.println("⚠️   Cannot delete — no student found with ID: " + id);
            }

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            System.err.println("❌  Delete failed: " + e.getMessage());
            throw e;
        }
    }
}
