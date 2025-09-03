package com.organicproduct.model;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Product {
	
	
	private String productId; 
	@NotBlank(message="Product Name should not be empty")
	private String productName;
	@Min(value=1, message="Quantity should be minimum 1")
	private int quantity;
	@Min(value=1, message="Cost per Kg should be minimum 1")
	private double costPerKg;
	@NotNull(message="Product Type should not be null")
	private String productType;
	

	
	
}
