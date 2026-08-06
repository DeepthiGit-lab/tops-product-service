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

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@Tag (
		name = "Product Management",
		description = "APIs for managing the product information"
		)
@RestController
@RequestMapping("/products")
public class ProductController {

	@Autowired
	private ProductService productService;
	
	@Operation(
		    summary = "Create Product",
		    description = "Creates a new product"
		)
	@ApiResponses({
        @ApiResponse(responseCode = "201", description = "Product created successfully"),
        @ApiResponse(responseCode = "400", description = "Validation failed")
})
	@PostMapping
	public ResponseEntity<ProductResponse> saveProduct(@Valid @RequestBody ProductRequest request) {

	    ProductResponse response = productService.saveProduct(request);

	    return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}
	
	@Operation(
		    summary = "Get Product By Id",
		    description = "Returns product details using product id"
		)
	@ApiResponses({
        @ApiResponse(responseCode = "200", description = "Product found"),
        @ApiResponse(responseCode = "404", description = "Product not found")
})
	@GetMapping("/{productId}")
	public ResponseEntity<ProductResponse> getProductById(@PathVariable Long productId) {

	    ProductResponse response = productService.getProductById(productId);

	    return ResponseEntity.ok(response);
	}
	
	@Operation(
		    summary = "Get All Products",
		    description = "Returns all available products"
		)
	@GetMapping
	public ResponseEntity<List<ProductResponse>> getAllProducts() {

	    List<ProductResponse> response = productService.getAllProducts();

	    return ResponseEntity.ok(response);
	}
	
	@Operation(
		    summary = "Update Product",
		    description = "Updates an existing product"
		)
	@PutMapping("/{productId}")
	public ResponseEntity<ProductResponse> updateProduct(
			 @Parameter(
		                description = "Unique Product Id",
		                example = "1"
		        )
			@PathVariable Long productId,
	                                                     @Valid @RequestBody ProductRequest request) {

	    ProductResponse response = productService.updateProduct(productId, request);

	    return ResponseEntity.ok(response);
	}

	@Operation(
		    summary = "Delete Product",
		    description = "Deletes a product"
		)
	@ApiResponses({
        @ApiResponse(responseCode = "204", description = "Product deleted successfully"),
        @ApiResponse(responseCode = "404", description = "Product not found")
})
	@DeleteMapping("/{productId}")
	public ResponseEntity<Void> deleteProduct(@PathVariable Long productId) {

	    productService.deleteProduct(productId);

	    return ResponseEntity.noContent().build();
	}

	@Operation(
		    summary = "Search Product",
		    description = "Searches products by product name"
		)
	@GetMapping("/search")
	public ResponseEntity<List<ProductResponse>> searchProducts(
			 @Parameter(
		                description = "Product Name",
		                example = "Leased Line"
		        )
			@RequestParam String productName) {

	    List<ProductResponse> response = productService.searchProducts(productName);

	    return ResponseEntity.ok(response);
	}
}
