package com.hibernate.HibernateORM;

import java.util.Arrays;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.hibernate.HibernateORM.entity.Actor;
import com.hibernate.HibernateORM.entity.Dept;
import com.hibernate.HibernateORM.entity.Employee;
import com.hibernate.HibernateORM.entity.Movies;


public class ManyToManyFetchData {
	public static void main(String[] args) {
		Configuration cfg = new Configuration();
		cfg.configure("hibernate.cfg.xml");
		SessionFactory factory = cfg.buildSessionFactory();

		Session session = factory.openSession();
		Transaction tx = session.beginTransaction();
		 
		Actor actor = session.get(Actor.class, 1);
		for (Movies aMovies : actor.getProtfolio()) {
			System.out.println(aMovies.getMName());
		}
      
			session.clear();
			session.close();
			factory.close();

	}

}
