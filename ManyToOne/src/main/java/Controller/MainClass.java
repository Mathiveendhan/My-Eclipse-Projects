package Controller;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class MainClass {
public static void main(String[] args)  {
	EntityManagerFactory emf=Persistence.createEntityManagerFactory("dev");
	EntityManager em=emf.createEntityManager();
	EntityTransaction et=em.getTransaction();
	
	Student s1=new Student();
	s1.setS_id(101);
	s1.setS_name("Ram");
	s1.setS_sec('A');
	
	Student s2=new Student();
	s2.setS_id(102);
	s2.setS_name("Abdul");
	s2.setS_sec('B');
	
	Student s3=new Student();
	s3.setS_id(103);
	s3.setS_name("John");
	s3.setS_sec('C');
	
	Trainer t1=new Trainer();
	t1.setT_id(201);
	t1.setT_name("dharshan");
	
	
	s1.setT1(t1);
	s2.setT1(t1);
	s3.setT1(t1);
	
	et.begin();
	em.persist(s1);
	em.persist(s2);
	em.persist(s3);
	em.persist(t1);
	et.commit();
	System.out.println("Done");
	
	
}
}
