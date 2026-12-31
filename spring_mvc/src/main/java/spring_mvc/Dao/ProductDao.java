package spring_mvc.Dao;

import org.springframework.stereotype.Component;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import spring_mvc.entity.Product;

@Component
public class ProductDao { 
	
	                      /* 
                             A DAO (Data Access Object) with Hibernate is a design pattern that separates
							 database operations (CRUD and queries) from your business logic, using
							 Hibernate (or JPA) under the hood to talk to the database 
						  */
	EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("dev");
	EntityManager entityManager = entityManagerFactory.createEntityManager();
	EntityTransaction entityTransaction = entityManager.getTransaction();

	public String insertProduct(Product product) {
		entityTransaction.begin();
		entityManager.persist(product);
		entityTransaction.commit();
		return "product data inserted";

	}
}
