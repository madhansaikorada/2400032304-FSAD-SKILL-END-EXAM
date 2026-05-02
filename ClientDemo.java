package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import java.util.Date;

public class ClientDemo {
    public static void main(String[] args) {
        SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
        Session session = factory.openSession();

        // Insert Operation
        Transaction tx1 = session.beginTransaction();
        Service s = new Service();
        s.setId(101);
        s.setName("Payment Gateway");
        s.setDate(new Date());
        s.setStatus("Active");
        session.save(s);
        tx1.commit();
        System.out.println("Record inserted successfully!");

        // Update Operation using HQL
        Transaction tx2 = session.beginTransaction();
        Query query = session.createQuery("update Service set name = :n, status = :st where id = :i");
        query.setParameter("n", "Payment Gateway v2");
        query.setParameter("st", "Inactive");
        query.setParameter("i", 101);
        int result = query.executeUpdate();
        tx2.commit();
        System.out.println("Record updated successfully! Rows affected: " + result);

        session.close();
        factory.close();
    }
}
