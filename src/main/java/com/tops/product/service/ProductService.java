package com.tops.product.service;

import com.tops.product.dto.ProductRequest;
import com.tops.product.dto.ProductResponse;

public interface ProductService {
	
	ProductResponse saveProduct(ProductRequest request);

}
