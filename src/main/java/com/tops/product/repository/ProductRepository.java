package com.tops.product.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tops.product.entity.Product;

public interface ProductRepository extends JpaRepository<Product,Long> {

}
