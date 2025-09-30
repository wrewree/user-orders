package com.example;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class Main {
    public static void main(String[] args) {
        SessionFactory sessionFactory = new Configuration()
                .configure()
                .buildSessionFactory();

        Session session = sessionFactory.openSession();
        session.beginTransaction();

        User user = new User("Vlad");
        session.save(user);

        session.getTransaction().commit();
        session.close();


        Session session1 = sessionFactory.openSession();
        session1.beginTransaction();

        User user1 = session1.get(User.class, 1L);
        session1.getTransaction().commit();
        session1.close();

        sessionFactory.close();

    }
}
