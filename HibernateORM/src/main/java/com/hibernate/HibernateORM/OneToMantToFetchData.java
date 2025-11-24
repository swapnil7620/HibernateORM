package com.hibernate.HibernateORM;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.hibernate.HibernateORM.entity.Dept;
import com.hibernate.HibernateORM.entity.Employee;

public class OneToMantToFetchData {

	public static void main(String[] args) {
		Configuration cfg = new Configuration();
		cfg.configure("hibernate.cfg.xml");
		SessionFactory factory = cfg.buildSessionFactory();

		Session session = factory.openSession();
		Transaction tx = session.beginTransaction();

	   Dept dept = session.get(Dept.class,1);
	   for (Employee emp:dept.getEmployee()) {
		   System.out.println(emp.getEName());	
	}
		 tx.commit();
		 session.clear();
		 session.close();
		 factory.close();
	}
}
