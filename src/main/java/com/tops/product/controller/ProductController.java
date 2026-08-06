package com.tops.product.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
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

import com.tops.product.dto.CommonApiResponse;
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
	
	private static final Logger logger = LoggerFactory.getLogger(ProductController.class);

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
	public ResponseEntity<CommonApiResponse<ProductResponse>> saveProduct(@Valid @RequestBody ProductRequest request) {
		
		logger.info("Create Product API invoked");

	    ProductResponse response = productService.saveProduct(request);
	    
	    logger.info("Create Product API completed successfully");

	    return ResponseEntity.status(HttpStatus.CREATED)
	            .body(CommonApiResponse.created(
	                    "Product created successfully",
	                    response));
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
	public ResponseEntity<CommonApiResponse<ProductResponse>> getProductById(@PathVariable Long productId) {
		
		 logger.info("Get Product API invoked with Product Id : {}", productId);

	    ProductResponse response = productService.getProductById(productId);
	    
	    logger.info("Product fetched successfully");

	    return ResponseEntity.ok(
	            CommonApiResponse.success(
	                    "Product fetched successfully",
	                    response));
	}
	
	@Operation(
		    summary = "Get All Products",
		    description = "Returns all available products"
		)
	@GetMapping
	public ResponseEntity<CommonApiResponse<List<ProductResponse>>> getAllProducts() {
		
		logger.info("Get All Products API invoked");

	    List<ProductResponse> response = productService.getAllProducts();
	    
	    logger.info("All products fetched successfully");

	    return ResponseEntity.ok(
	            CommonApiResponse.success(
	                    "Products fetched successfully",
	                    response));
	}
	
	@Operation(
		    summary = "Update Product",
		    description = "Updates an existing product"
		)
	@PutMapping("/{productId}")
	public ResponseEntity<CommonApiResponse<ProductResponse>> updateProduct(
			 @Parameter(
		                description = "Unique Product Id",
		                example = "1"
		        )
			@PathVariable Long productId,
	                                                     @Valid @RequestBody ProductRequest request) {
		
		logger.info("Update Product API invoked for Product Id : {}", productId);

	    ProductResponse response = productService.updateProduct(productId, request);
	    
	    logger.info("Product updated successfully");

	    return ResponseEntity.ok(
	            CommonApiResponse.success(
	                    "Product updated successfully",
	                    response));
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
	public ResponseEntity<CommonApiResponse<Void>> deleteProduct(@PathVariable Long productId) {
		
		logger.info("Delete Product API invoked for Product Id : {}", productId);

	    productService.deleteProduct(productId);
	    
	    logger.info("Product deleted successfully");

	    return ResponseEntity.ok(
	            CommonApiResponse.success(
	                    "Product deleted successfully",
	                    null));
	}

	@Operation(
		    summary = "Search Product",
		    description = "Searches products by product name"
		)
	@GetMapping("/search")
	public ResponseEntity<CommonApiResponse<List<ProductResponse>>> searchProducts(
			 @Parameter(
		                description = "Product Name",
		                example = "Leased Line"
		        )
			@RequestParam String productName) {
		
		logger.info("Search Product API invoked with Product Name : {}", productName);

	    List<ProductResponse> response = productService.searchProducts(productName);
	    
	    logger.info("Search completed successfully");

	    return ResponseEntity.ok(
	            CommonApiResponse.success(
	                    "Products fetched successfully",
	                    response));
	}
}
