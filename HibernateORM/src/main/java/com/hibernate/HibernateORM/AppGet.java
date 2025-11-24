package com.hibernate.HibernateORM;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.hibernate.HibernateORM.entity.Student;


public class AppGet {
	public static void main(String[] args) {
		Configuration cfg = new Configuration();
		cfg.configure("hibernate.cfg.xml");
		SessionFactory factory = cfg.buildSessionFactory();
		Session session = factory.openSession();
		
		Student student1 = session.get(Student.class, 2);// query
		System.out.println("hello");
		System.out.println(student1);

		Student student2 = session.get(Student.class, 2);// no query
		System.out.println(student2);
		System.out.println(student1==student2);
		System.out.println(student1.equals(student2));
		session.clear();
		session.close();
		factory.close();

	}


}
