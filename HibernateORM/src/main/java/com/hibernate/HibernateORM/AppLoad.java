package com.hibernate.HibernateORM;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.hibernate.HibernateORM.entity.Student;


public class AppLoad {
	public static void main(String[] args) {
		Configuration cfg = new Configuration();
		cfg.configure("hibernate.cfg.xml");
		SessionFactory factory = cfg.buildSessionFactory();
		Session session = factory.openSession();
		
		Student student = session.load(Student.class,3);
		System.out.println(student.getClass().getName());
		System.out.println(student.getRollNumber());
		session.clear();
		session.close();
		factory.close();

	}


}
