package com.tops.product.service;

import java.util.List;

import com.tops.product.dto.ProductRequest;
import com.tops.product.dto.ProductResponse;

public interface ProductService {
	
	ProductResponse saveProduct(ProductRequest request);
	ProductResponse getProductById(Long productId);
	List<ProductResponse> getAllProducts();
	ProductResponse updateProduct(Long productId, ProductRequest request);
    void deleteProduct(Long productId);
    List<ProductResponse> searchProducts(String productName);
}
