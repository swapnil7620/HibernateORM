package com.hibernate.HibernateORM;

import java.util.Arrays;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.hibernate.HibernateORM.entity.Dept;
import com.hibernate.HibernateORM.entity.Employee;


public class OneToManyDemo {
	public static void main(String[] args) {
		Configuration cfg = new Configuration();
		cfg.configure("hibernate.cfg.xml");
		SessionFactory factory = cfg.buildSessionFactory();

		Session session = factory.openSession();
		Transaction tx = session.beginTransaction();

		 
		 Employee emp1 = Employee.builder()
				 .eName("Nishant")
				  .eSalary(10000.0)
				  .build();
		 
		 Employee emp2 = Employee.builder()
				 .eName("Swapnil")
				  .eSalary(20000.0)
				  .build();
		 
		 Employee emp3 = Employee.builder()
				 .eName("Akshay")
				  .eSalary(8000.0)
				  .build();
		 
		 Employee emp4 = Employee.builder()
				 .eName("Vishal")
				  .eSalary(7000.0)
				  .build();
		 Employee emp5 = Employee.builder()
				 .eName("Vaibhav")
				  .eSalary(4000.0)
				  .build();
		 
		 
		 List<Employee> itDeptEmployees = Arrays.asList(emp1,emp2);
		 List<Employee> salesDeptEmployees = Arrays.asList(emp3,emp4);
		 List<Employee> marketDeptEmployees = Arrays.asList(emp5);
		 Dept dept1 = Dept.builder()
				 .dName("IT")
				 .dCity("Pune")
				 .employee(itDeptEmployees)
				 .build();
		
		 Dept dept2 = Dept.builder()
				 .dName("Sales")
				 .employee(salesDeptEmployees)
				 .dCity("Delhi")
				 .build();
		 
		 Dept dept3 = Dept.builder()
				 .dName("Market")
				 .employee(marketDeptEmployees)
				 .dCity("Kolkatta")
				 .build();
		 
			session.save(dept1);
			session.save(dept2);
			session.save(dept3);
		
			tx.commit();
			session.clear();
			session.close();
			factory.close();

	}

}
