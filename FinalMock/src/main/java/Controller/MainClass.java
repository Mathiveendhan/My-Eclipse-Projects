package Controller;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class MainClass {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
//		Employee e1=new Employee();
//		e1.setE_id(101);
//		e1.setE_name("Ram");
//		e1.setE_sal(45678.89);
//		
//		Employee e2=new Employee();
//		e2.setE_id(102);
//		e2.setE_name("Abdul");
//		e2.setE_sal(45678.89);
//		
//		Employee e3=new Employee();
//		e3.setE_id(103);
//		e3.setE_name("John");
//		e3.setE_sal(45678.89);
//		
//		List<Employee> l1=new ArrayList<>();
//		l1.add(e1);
//		l1.add(e2);
//		l1.add(e3);
//		
//		Company c1=new Company();
//		c1.setC_id(201);
//		c1.setC_name("Google");
//		c1.setC_address("bengaluru");
//		c1.setL1(l1);
//		
//		et.begin();
//		em.persist(c1);
//		em.persist(e1);
//		em.persist(e2);
//		em.persist(e3);
//		et.commit();
//		System.out.println("Done");
		
//		//Update
//		Employee e4=em.find(Employee.class,101);
//		e4.setE_name("Rama");
//		et.begin();
//		em.persist(e4);
//		et.commit();
//		System.out.println("Value updated");
		
//		//fetched
//		Employee e5=em.find(Employee.class, 101);
//		System.out.println(e5.getE_id()+" "+e5.getE_name()+" "+e5.getE_sal());
//		System.out.println("value displayed");
		
//		Employee e6=new Employee();
//		e6.setE_id(104);
//		e6.setE_name("ABC");
//		e6.setE_sal(45678.89);
//		et.begin();
//		em.persist(e6);
//		et.commit();
//		System.out.println("value added");
		
		Employee e7=em.find(Employee.class, 104);
		et.begin();
		em.remove(e7);
		et.commit();
		System.out.println("Value deleted");
		
	}
}
