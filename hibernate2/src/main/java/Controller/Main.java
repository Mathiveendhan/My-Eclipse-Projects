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
		
//		labour l1=new labour();
//		l1.setLabour_id(1);
//		l1.setLabour_name("chris");
//		et.begin();
//		em.persist(l1);
//		et.commit();
//		System.out.println("value inserted");
//		
//		labour l2=new labour();
//		l2.setLabour_id(2);
//		l2.setLabour_name("abdul");
//		et.begin();
//		em.persist(l2);
//		et.commit();
//		System.out.println("value inserted");
		
//		labour l3=em.find(labour.class, 2);
//		l3.setLabour_name("abdulKhan");
//		et.begin();
//		em.persist(l3);
//		et.commit();
//		System.out.println("value updated");
		
		labour l5=em.find(labour.class, 1);
		System.out.println(l5.getLabour_id()+" "+l5.getLabour_name()+" "+l5.getLabour_batch());
		et.begin();
		em.persist(l5);
		et.commit();
		System.out.println("values readed");
		
		
		
//		labour l4=em.find(labour.class, 2);
//		et.begin();
//		em.remove(l4);
//		et.commit();
//		System.out.println("value deleted");
		
	}
}
