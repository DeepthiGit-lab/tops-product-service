package com.tops.product.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class ProductResponse {
	
	 @Schema(
	            description = "Unique Product Id",
	            example = "1"
	    )
	private Long productId;

	 @Schema(
		        description = "Unique Product Code",
		        example = "LL001"
		)
    private String productCode;

    @Schema(
            description = "Product Name",
            example = "Leased Line"
    )
    private String productName;

    @Schema(
            description = "Product Category",
            example = "Internet"
    )
    private String category;

    @Schema(
            description = "Product Description",
            example = "Dedicated Internet Connection"
    )
    private String description;

    @Schema(
            description = "Product Status",
            example = "ACTIVE"
    )
    private String status;


}
