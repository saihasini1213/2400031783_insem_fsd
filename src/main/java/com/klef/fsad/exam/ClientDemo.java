package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import java.util.Date;

public class ClientDemo {
    
    public static void main(String[] args) {
        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(Course.class)
                .buildSessionFactory();
        
        Session session = factory.getCurrentSession();
        
        try {
            session.beginTransaction();
            
            // Insert a new record
            Course course = new Course("Java Programming", "Learn Java basics", new Date(), "Active");
            session.save(course);
            
            session.getTransaction().commit();
            
            // View the record based on ID
            session = factory.getCurrentSession();
            session.beginTransaction();
            
            Course retrievedCourse = session.get(Course.class, 1);
            if (retrievedCourse != null) {
                System.out.println("Retrieved Course: " + retrievedCourse);
            }
            
            session.getTransaction().commit();
            
        } finally {
            factory.close();
        }
    }
}
