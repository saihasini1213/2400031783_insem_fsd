package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.util.Date;

public class ClientDemo {

public static void main(String[] args) {

Configuration cfg = new Configuration();
cfg.configure();

SessionFactory sf = cfg.buildSessionFactory();
Session session = sf.openSession();

session.beginTransaction();

Course c = new Course();
c.setName("AI");
c.setDescription("Artificial Intelligence");
c.setDate(new Date());
c.setStatus("Active");

session.save(c);

session.getTransaction().commit();

System.out.println("Record Inserted");

// View by ID
Course c1 = session.get(Course.class,1);

System.out.println("Course Name : "+c1.getName());
System.out.println("Description : "+c1.getDescription());

session.close();
sf.close();
}
}