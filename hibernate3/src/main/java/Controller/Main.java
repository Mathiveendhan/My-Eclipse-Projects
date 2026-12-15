package Controller;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class Main {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();

//		Bank b1=new Bank();
//		b1.setId(1);
//		b1.setName("ragu");
//		et.begin();
//		em.persist(b1);
//		et.commit();
//		System.out.println("value inserted");
//		
//		Bank b2=new Bank();
//		b2.setId(2);
//		b2.setName("ragunath");
//		et.begin();
//		em.persist(b2);
//		et.commit();
//		System.out.println("value inserted");

//		Bank b3=em.find(Bank.class, 2);
//		b3.setName("John");
//		et.begin();
//		em.persist(b3);
//		et.commit();
//		System.out.println("value updated");

//		Bank b4=em.find(Bank.class, 2);
//		et.begin();
//		em.remove(b4);
//		et.commit();
//		System.out.println("values deleted");

		Bank b5 = em.find(Bank.class, 1);
		System.out.println(b5.getId() + " " + b5.getName());
		et.begin();
		em.persist(b5);
		et.commit();
		System.out.println("values readed");
	}
}
