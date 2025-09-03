package com.organicproduct.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.organicproduct.exception.InvalidProductException;
import com.organicproduct.model.Product;
import com.organicproduct.service.IProductService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/products")
public class ProductController {
	
	@Autowired
	private IProductService productService;
	
	@PostMapping("/add")
	public ResponseEntity<Product> addProduct(@Valid @RequestBody Product product) throws InvalidProductException {
		Product savedProduct = productService.addProduct(product);
		return new ResponseEntity<>(savedProduct, HttpStatus.CREATED);
	}
	
	@PutMapping("/updateProductQuantity/{productId}")
	public ResponseEntity<Product> updateProductQuantity(@PathVariable String productId, @RequestParam int quantity) throws InvalidProductException {
		Product updatedProduct = productService.updateProductQuantity(productId, quantity);
		return new ResponseEntity<>(updatedProduct, HttpStatus.OK);
	}
	
	@GetMapping("/viewOrganicProduct/{productType}")
	public ResponseEntity<List<Product>> viewOrganicProduct(@PathVariable String productType) {
		List<Product> products = productService.viewOrganicProduct(productType);
		return new ResponseEntity<>(products, HttpStatus.OK);
	}
	
	@GetMapping("/viewAll")
	public ResponseEntity<List<Product>> viewAllProduct() {
		List<Product> products = productService.viewAllProduct();
		return new ResponseEntity<>(products, HttpStatus.OK);
	}
}