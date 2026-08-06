package com.tops.product.service.impl;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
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
	
	private static final Logger logger = LoggerFactory.getLogger(ProductServiceImpl.class);
	
	@Autowired
	private ProductRepository productRepo;

	@Override
	public ProductResponse saveProduct(ProductRequest request) {
		
		logger.info("Saving Product with Product Code : {}", request.getProductCode());
		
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
        
        logger.info("Product saved successfully with Product Id : {}",
                product.getProductId());
        
		return response;
	}

	@Override
	public ProductResponse getProductById(Long productId) {
		
		logger.info("Fetching Product with Product Id : {}", productId);
		
		Product product = productRepo.findById(productId)
		.orElseThrow(() -> new ProductNotFoundException("Product not found with ID : " + productId));
		
		ProductResponse response = new ProductResponse();

	    response.setProductId(product.getProductId());
	    response.setProductCode(product.getProductCode());
	    response.setProductName(product.getProductName());
	    response.setCategory(product.getCategory());
	    response.setDescription(product.getDescription());
	    response.setStatus(product.getStatus());
	    
	    logger.info("Product fetched successfully");
	    
		return response;
	}

	@Override
	public List<ProductResponse> getAllProducts() {
		
		logger.info("Fetching all products");
		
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

                logger.info("Total Products Found : {}", products.size());
                
                return response;
			}
					).collect(Collectors.toList());
	}
	
	@Override
	public ProductResponse updateProduct(Long productId, ProductRequest request) {
		
		logger.info("Updating Product with Product Id : {}", productId);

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
	    
	    logger.info("Product updated successfully");

	    return response;
	}
	
	@Override
	public void deleteProduct(Long productId) {
		
		logger.info("Deleting Product with Product Id : {}", productId);

	    Product product = productRepo.findById(productId)
	            .orElseThrow(() ->
	                    new ProductNotFoundException("Product not found with ID : " + productId));

	    productRepo.delete(product);
	    
	    logger.info("Product deleted successfully");
	}
	
	@Override
	public List<ProductResponse> searchProducts(String productName) {
		
		logger.info("Searching Products with Product Name : {}", productName);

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

	                logger.info("Search completed. Total Products Found : {}",
	                        products.size());
	                
	                return response;

	            }).toList();
	}

}
