package com.example;

import com.example.hibernate.Student;
import com.example.hibernate.HibernateUtil;
import org.hibernate.Session;

public class Main {
    public static void main(String[] args) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        session.beginTransaction();

        // ✅ Pass all required parameters (name, course, marks)
        Student student = new Student("Ashmit", "Java", 88.5);

        session.persist(student);
        session.getTransaction().commit();
        session.close();

        System.out.println("✅ Student saved successfully!");
    }
}
