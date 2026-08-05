package com.tops.product.service.impl;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tops.product.dto.ProductRequest;
import com.tops.product.dto.ProductResponse;
import com.tops.product.entity.Product;
import com.tops.product.exception.ProductNotFoundException;
import com.tops.product.repository.ProductRepository;
import com.tops.product.service.ProductService;

@Service
public class ProductServiceImpl implements ProductService {
	
	@Autowired
	private ProductRepository productRepo;

	@Override
	public ProductResponse saveProduct(ProductRequest request) {
		
		Product product = new Product();
		
		product.setProductCode(request.getProductCode());
		product.setProductName(request.getProductName());
        product.setCategory(request.getCategory());
        product.setDescription(request.getDescription());
        product.setStatus(request.getStatus());
        
        product = productRepo.save(product);
		
        ProductResponse response = new ProductResponse();
        
        response.setProductId(product.getProductId());
        response.setProductCode(product.getProductCode());
        response.setProductName(product.getProductName());
        response.setCategory(product.getCategory());
        response.setDescription(product.getDescription());
        response.setStatus(product.getStatus());
        
		return response;
	}

	@Override
	public ProductResponse getProductById(Long productId) {
		
		Product product = productRepo.findById(productId)
		.orElseThrow(() -> new ProductNotFoundException("Product not found with ID : " + productId));
		
		ProductResponse response = new ProductResponse();

	    response.setProductId(product.getProductId());
	    response.setProductCode(product.getProductCode());
	    response.setProductName(product.getProductName());
	    response.setCategory(product.getCategory());
	    response.setDescription(product.getDescription());
	    response.setStatus(product.getStatus());
	    
		return response;
	}

	@Override
	public List<ProductResponse> getAllProducts() {
		
		List<Product> products = productRepo.findAll();
		
		return products.stream()
			.map(product ->
			{
				ProductResponse response = new ProductResponse();
				
				response.setProductId(product.getProductId());
                response.setProductCode(product.getProductCode());
                response.setProductName(product.getProductName());
                response.setCategory(product.getCategory());
                response.setDescription(product.getDescription());
                response.setStatus(product.getStatus());

                return response;
			}
					).collect(Collectors.toList());
	}
	
	@Override
	public ProductResponse updateProduct(Long productId, ProductRequest request) {

	    Product product = productRepo.findById(productId)
	            .orElseThrow(() ->
	                    new ProductNotFoundException("Product not found with ID : " + productId));

	    product.setProductCode(request.getProductCode());
	    product.setProductName(request.getProductName());
	    product.setCategory(request.getCategory());
	    product.setDescription(request.getDescription());
	    product.setStatus(request.getStatus());

	    product = productRepo.save(product);

	    ProductResponse response = new ProductResponse();

	    response.setProductId(product.getProductId());
	    response.setProductCode(product.getProductCode());
	    response.setProductName(product.getProductName());
	    response.setCategory(product.getCategory());
	    response.setDescription(product.getDescription());
	    response.setStatus(product.getStatus());

	    return response;
	}
	
	@Override
	public void deleteProduct(Long productId) {

	    Product product = productRepo.findById(productId)
	            .orElseThrow(() ->
	                    new ProductNotFoundException("Product not found with ID : " + productId));

	    productRepo.delete(product);
	}
	
	@Override
	public List<ProductResponse> searchProducts(String productName) {

	    List<Product> products =
	            productRepo.findByProductNameContainingIgnoreCase(productName);

	    return products.stream()
	            .map(product -> {

	                ProductResponse response = new ProductResponse();

	                response.setProductId(product.getProductId());
	                response.setProductCode(product.getProductCode());
	                response.setProductName(product.getProductName());
	                response.setCategory(product.getCategory());
	                response.setDescription(product.getDescription());
	                response.setStatus(product.getStatus());

	                return response;

	            }).toList();
	}

}
