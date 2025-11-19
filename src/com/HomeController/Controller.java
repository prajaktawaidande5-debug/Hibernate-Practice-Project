package com.HomeController;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.Entity.Employee;

public class Controller {

    public static void main(String[] args) {

        // Load configuration
        Configuration config = new Configuration().configure("hibernate.cfg.xml");

        // Build session factory
        SessionFactory sf = config.buildSessionFactory();

        // Open session
        Session s = sf.openSession();

        // Begin transaction
        s.beginTransaction();

        // Create employee object
        Employee emp = new Employee();
        emp.setEid(101);
        emp.setEname("Raj");
        emp.setEaddress("PCMC");

        // Save to database
        s.save(emp);

        // Commit transaction
        s.getTransaction().commit();

        // Close session and factory
        s.close();
        sf.close();

        System.out.println("Employee saved");
    }
}