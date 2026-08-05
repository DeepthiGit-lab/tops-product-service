package com.tops.product.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.tops.product.dto.ProductRequest;
import com.tops.product.dto.ProductResponse;
import com.tops.product.service.ProductService;

@RestController
@RequestMapping("/products")
public class ProductController {

	@Autowired
	private ProductService productService;
	
	@PostMapping
	public ResponseEntity<ProductResponse> saveProduct(@RequestBody ProductRequest request) {

	    ProductResponse response = productService.saveProduct(request);

	    return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}
	
	@GetMapping("/{productId}")
	public ResponseEntity<ProductResponse> getProductById(@PathVariable Long productId) {

	    ProductResponse response = productService.getProductById(productId);

	    return ResponseEntity.ok(response);
	}
	
	@GetMapping
	public ResponseEntity<List<ProductResponse>> getAllProducts() {

	    List<ProductResponse> response = productService.getAllProducts();

	    return ResponseEntity.ok(response);
	}
	
	@PutMapping("/{productId}")
	public ResponseEntity<ProductResponse> updateProduct(@PathVariable Long productId,
	                                                     @RequestBody ProductRequest request) {

	    ProductResponse response = productService.updateProduct(productId, request);

	    return ResponseEntity.ok(response);
	}

	@DeleteMapping("/{productId}")
	public ResponseEntity<Void> deleteProduct(@PathVariable Long productId) {

	    productService.deleteProduct(productId);

	    return ResponseEntity.noContent().build();
	}

	@GetMapping("/search")
	public ResponseEntity<List<ProductResponse>> searchProducts(@RequestParam String productName) {

	    List<ProductResponse> response = productService.searchProducts(productName);

	    return ResponseEntity.ok(response);
	}
}
