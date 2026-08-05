package com.tops.product.dto;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class ProductRequest {
	
		private String productCode;

	    private String productName;

	    private String category;

	    private String description;

	    private String status;

}
