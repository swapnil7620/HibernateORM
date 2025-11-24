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


public class ManyToManyDemo {
	public static void main(String[] args) {
		Configuration cfg = new Configuration();
		cfg.configure("hibernate.cfg.xml");
		SessionFactory factory = cfg.buildSessionFactory();

		Session session = factory.openSession();
		Transaction tx = session.beginTransaction();
		 
        Movies movies1 = Movies.builder()
        		.mName("CE")
        		.ryear(2017)
        		.build();
		 
        Movies movies2 = Movies.builder()
        		.mName("Jawan")
        		.ryear(2024)
        		.build();
        Movies movies3 = Movies.builder()
        		.mName("RR")
        		.ryear(2017)
        		.build();
		 
		List<Movies> srkMovies = Arrays.asList(movies1 ,movies2);
		List<Movies> akMovies = Arrays.asList(movies2);
		List<Movies> dpList = Arrays.asList(movies3);
		
		
		Actor actor1 = Actor.builder()
				 .aName("SRK")
				 .age(60)
				 .protfolio(srkMovies)
				  .build();
		 Actor actor2 = Actor.builder()
				 .aName("DP")
				 .age(50)
				 .protfolio(dpList)
				  .build();
		 Actor actor3 = Actor.builder()
				 .aName("AK")
				 .age(61)
				 .protfolio(akMovies)
				  .build();
         
			session.save(actor1);
			session.save(actor2);
			session.save(actor3);
			tx.commit();
			session.clear();
			session.close();
			factory.close();

	}

}
