package com.organicproduct.controller;

import java.util.List;

import org.springframework.web.bind.annotation.RestController;

import com.organicproduct.exception.InvalidProductException;
import com.organicproduct.model.Product;

@RestController
public class ProductController {
	
	
	public Product addProduct(Product product) throws InvalidProductException
	{
		return null;
	}
	
	public Product updateProductQuantity(String productId, int quantity) throws InvalidProductException {
		
		return null;
	
	}
	public List<Product> viewOrganicProduct( String productType) {
		return null;
	}
	public List<Product> viewAllProduct() {
		return null;
	}
}
