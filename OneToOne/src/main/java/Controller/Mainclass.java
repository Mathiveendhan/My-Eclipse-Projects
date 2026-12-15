package Controller;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class Mainclass {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
			
		Person p1=new Person();
		Person p2=new Person();
		Aadhar a1=new Aadhar();
		Aadhar a2=new Aadhar();
		
		a1.setA_id(234567890123l);
		a1.setP1(p1);
		
		a2.setA_id(987654321012l);
		a2.setP1(p2);

		p1.setP_id(1);
		p1.setP_name("ram");
		p1.setP_no(2345678909l);
		p1.setA1(a1);
	
		p2.setP_id(2);
		p2.setP_name("raguman");
		p2.setP_no(234567890l);
		p2.setA1(a2);

		
		et.begin();
		em.persist(p1);
		em.persist(p2);
		em.persist(a1);
		em.persist(a2);
		et.commit();
		System.out.println("Done");
		
	}
}
