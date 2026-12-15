package Controller;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class MainClass {

	public static void main(String[] args) {

		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");

		EntityManager em = emf.createEntityManager();

		EntityTransaction et = em.getTransaction();

		Student s1 = new Student();
		s1.setS_id(101);
		s1.setS_name("Ram");
		s1.setS_sec('A');

		Student s2 = new Student();
		s2.setS_id(102);
		s2.setS_name("Abdul");
		s2.setS_sec('B');

		Student s3 = new Student();
		s3.setS_id(103);
		s3.setS_name("John");
		s3.setS_sec('C');

		Trainer t1 = new Trainer();
		t1.setT_id(201);
		t1.setT_name("shankar");
		t1.setSal(578929.0);

		Trainer t2 = new Trainer();
		t2.setT_id(202);
		t2.setT_name("prajwhal");
		t2.setSal(578929.0);

		Trainer t3 = new Trainer();
		t3.setT_id(203);
		t3.setT_name("shashank");
		t3.setSal(578929.0);

		// Student List
		List<Student> l1 = new ArrayList<Student>();

		l1.add(s1);
		l1.add(s2);
		l1.add(s3);

		// Trainer List
		List<Trainer> l2 = new ArrayList<Trainer>();

		l2.add(t1);
		l2.add(t2);
		l2.add(t3);

		// Assigning lists

		s1.setL1(l2);
		s2.setL1(l2);
		s3.setL1(l2);

		t1.setL1(l1);
		t2.setL1(l1);
		t3.setL1(l1);

		// Persisting

		et.begin();

		em.persist(t1);
		em.persist(t2);
		em.persist(t3);

		em.persist(s1);
		em.persist(s2);
		em.persist(s3);

		et.commit();

		System.out.println("Done");

		em.close();
		emf.close();
	}
}