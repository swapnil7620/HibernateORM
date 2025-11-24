package com.hibernate.HibernateORM;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.hibernate.HibernateORM.entity.Student;


public class SecondLevelCacheDemo {
	public static void main(String[] args) {
		Configuration cfg = new Configuration();
		cfg.configure("hibernate.cfg.xml");
		SessionFactory factory = cfg.buildSessionFactory();
		Session session1 = factory.openSession();
		Session session2 = factory.openSession();
		
		Student student1 = session1.get(Student.class, 2);// query
		System.out.println("hello");
		System.out.println(student1);

		Student student2 = session2.get(Student.class, 2);
		System.out.println(student2);
		
		session1.close();
		session2.close();
		factory.close();

	}


}
