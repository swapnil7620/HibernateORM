package com.hibernate.HibernateORM;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.hibernate.HibernateORM.entity.CheifMinister;
import com.hibernate.HibernateORM.entity.State;


public class OneToOneDemo {
	public static void main(String[] args) {
		Configuration cfg = new Configuration();
		cfg.configure("hibernate.cfg.xml");
		SessionFactory factory = cfg.buildSessionFactory();

		Session session = factory.openSession();
		Transaction tx = session.beginTransaction();

		CheifMinister cheifMinister1 = CheifMinister.builder()
			      .cName("fadnavis")
			      .age(55)
			      .build();

     	CheifMinister cheifMinister2 = CheifMinister.builder()
			      .cName("Sharma").
			      age(50).
			      build();
	    CheifMinister cheifMinister3 = CheifMinister.builder().
			      cName("Biswa")
			      .age(55).
			      build();
	
		State state1 = State.builder()
				   .sName("Maharashtra")
				   .capital("Mumbai")
				   .cheifMinister(cheifMinister1)
				   .build();
		State state2 = State.builder()
				   .sName("Rajasthan")
				   .capital("Jaipur")
				   .cheifMinister(cheifMinister2)
				   .build();
		State state3 = State.builder()
				   .sName("Aasam")
				   .capital("Dispur")
				   .cheifMinister(cheifMinister3)
				   .build();
	
		session.save(state1);
		session.save(state2);
		session.save(state3);
		
		tx.commit();
//		session.clear();
		session.close();
		factory.close();

	}

}
