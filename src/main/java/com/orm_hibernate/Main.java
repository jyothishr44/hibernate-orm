package com.orm_hibernate;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Main
{
    public static void main(String[] args)
    {
        Student student = new Student();
        student.setId(589);
        student.setName("Jyothish r");
        student.setGender("male");
        student.setAge(21);

      Configuration configuration =   new Configuration()
                .addAnnotatedClass(com.orm_hibernate.Student.class)
                .configure("hibernate.xml");
        try(SessionFactory sessionFactory = configuration.buildSessionFactory())
        {
            Session session = sessionFactory.openSession();
            Transaction transaction = session.beginTransaction();
            //session.persist(student);
            session.merge(student);
            transaction.commit();
            session.close();
            sessionFactory.close();
        }

    }
}
