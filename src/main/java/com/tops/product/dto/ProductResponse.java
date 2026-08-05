package com.tops.product.dto;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class ProductResponse {
	
	private Long productId;

    private String productCode;

    private String productName;

    private String category;

    private String description;

    private String status;


}
