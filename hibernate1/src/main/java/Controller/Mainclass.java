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

//		Student s1 = new Student();
//		s1.setStu_id(1);
//		s1.setStu_name("Rama");
//		s1.setStu_sec('A');
//		et.begin();
//		em.persist(s1);
//		et.commit();
//		System.out.println("values are inserted");
		
//		Student s4 = new Student();
//		s4.setStu_id(2);
//		s4.setStu_name("Rama");
//		s4.setStu_sec('A');
//		et.begin();
//		em.persist(s4);
//		et.commit();
//		System.out.println("values are inserted");
//
//		// Update
//		Student s2 = em.find(Student.class, 1);
//		s2.setStu_name("Ram");
//		et.begin();
//		em.persist(s2);
//		et.commit();
//		System.out.println("values update");
//
//		// fetch
//		Student s3 = em.find(Student.class, 1);
//		System.out.println(s3.getStu_id() + " " + s3.getStu_name() + " " + s3.getStu_sec());
//		et.begin();
//		em.persist(s3);
//		System.out.println("values fetched");

//		//delete
		Student s5 = em.find(Student.class, 2);
		et.begin();
		em.remove(s5);
		et.commit();
		System.out.println("value deleted");

	}
}