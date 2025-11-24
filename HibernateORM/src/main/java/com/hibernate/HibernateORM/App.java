package com.hibernate.HibernateORM;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.hibernate.HibernateORM.entity.Student;

/**
 * Hello world!
 *
 */
public class App {
	public static void main(String[] args) {
		Configuration cfg = new Configuration();
		cfg.configure("hibernate.cfg.xml");
		SessionFactory factory = cfg.buildSessionFactory();

		Session session = factory.openSession();
		Transaction tx = session.beginTransaction();

		Student s1 = new Student(45, "Rohit", "NYNC", 75.25,50);
		session.save(s1);
		Student s2 = new Student();
		s2.setSName("Kohli");
		s2.setCName("Nync");
		s2.setMarks(60.20);
		session.save(s2);
		Student s3 = new Student();
		s3.setSName("Dhoni");
		s3.setCName("Nync");
		s3.setMarks(90.20);
		session.save(s3);

        Student student = Student.builder()
        		        .sName("Swapnil")
                        .cName("Nync")
                        .build();
        session.save(student);
		tx.commit();
		System.out.println("Inserted data sussesfully into the database");
		session.clear();
		session.close();
		factory.close();

	}


}
