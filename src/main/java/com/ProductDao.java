package com;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ProductDao {

	EntityManager em;

	@Autowired
	public ProductDao(EntityManager em) {
		this.em = em;
	}

	// CREATE
	public void saveProduct(Product p) {
		EntityTransaction et = em.getTransaction();
		et.begin();
		em.persist(p);
		et.commit();
	}

	// READ BY ID
	public Product getProductById(int id) {
		return em.find(Product.class, id);
	}

	// UPDATE
	public void updateProduct(Product updatedProduct) {
		EntityTransaction et = em.getTransaction();
		et.begin();
		em.merge(updatedProduct); // merge handles both attach + update
		et.commit();
	}

	// DELETE by ID
	public void deleteProductById(int id) {
		EntityTransaction et = em.getTransaction();
		Product product = em.find(Product.class, id);
		if (product != null) {
			et.begin();
			em.remove(product);
			et.commit();
		}
		
	}

}
