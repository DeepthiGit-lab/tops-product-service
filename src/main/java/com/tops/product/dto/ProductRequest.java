package com.tops.product.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class ProductRequest {
	
	@Schema(
	        description = "Unique Product Code",
	        example = "LL001"
	)
	   @NotBlank(message = "Product Code is required")
	    private String productCode;

	@Schema(
	        description = "Product Name",
	        example = "Leased Line"
	)
	    @NotBlank(message = "Product Name is required")
	    private String productName;

	@Schema(
	        description = "Product Category",
	        example = "Internet"
	)
	    @NotBlank(message = "Category is required")
	    private String category;

	@Schema(
            description = "Product Description",
            example = "Dedicated Internet Connection"
    )
	    @NotBlank(message = "Description is required")
	    private String description;

	    @Schema(
	            description = "Product Status",
	            example = "ACTIVE"
	    )
	    @NotBlank(message = "Status is required")
	    private String status;

}
