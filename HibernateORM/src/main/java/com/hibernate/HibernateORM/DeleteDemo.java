package com.hibernate.HibernateORM;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.hibernate.HibernateORM.entity.State;
import com.hibernate.HibernateORM.entity.Student;

/**
 * Hello world!
 *
 */
public class DeleteDemo {
	public static void main(String[] args) {
		Configuration cfg = new Configuration();
		cfg.configure("hibernate.cfg.xml");
		SessionFactory factory = cfg.buildSessionFactory();

		Session session = factory.openSession();
		Transaction tx = session.beginTransaction();

		 State state = session.get(State.class, 1);
		 session.delete(state);
		 tx.commit();
		 session.clear();
		 session.close();
		 factory.close();

	}


}
