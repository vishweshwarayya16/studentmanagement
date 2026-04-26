package com.college.util;

import com.college.entity.Student;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

/**
 * HibernateUtil
 * Singleton class to build and provide the Hibernate SessionFactory.
 * SessionFactory is thread-safe and expensive to create — create it once.
 */
public class HibernateUtil {

    private static SessionFactory sessionFactory;

    // Private constructor — utility class, no instantiation
    private HibernateUtil() {}

    /**
     * Returns the singleton SessionFactory.
     * Builds it on first call using hibernate.cfg.xml + annotated entities.
     */
    public static SessionFactory getSessionFactory() {
        if (sessionFactory == null) {
            synchronized (HibernateUtil.class) {
                if (sessionFactory == null) {
                    try {
                        sessionFactory = new Configuration()
                                .configure("hibernate.cfg.xml")   // loads src/main/resources/hibernate.cfg.xml
                                .addAnnotatedClass(Student.class) // register entity
                                .buildSessionFactory();

                        System.out.println("✅  SessionFactory created successfully.");
                    } catch (Exception e) {
                        System.err.println("❌  Failed to create SessionFactory: " + e.getMessage());
                        throw new RuntimeException("SessionFactory initialization failed.", e);
                    }
                }
            }
        }
        return sessionFactory;
    }

    /**
     * Closes the SessionFactory — call once at application shutdown.
     */
    public static void shutdown() {
        if (sessionFactory != null && !sessionFactory.isClosed()) {
            sessionFactory.close();
            System.out.println("✅  SessionFactory closed.");
        }
    }
}
