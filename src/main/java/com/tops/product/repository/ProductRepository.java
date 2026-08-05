package com.tops.product.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tops.product.entity.Product;

public interface ProductRepository extends JpaRepository<Product,Long> {

	List<Product> findByProductNameContainingIgnoreCase(String productName);
	
}
