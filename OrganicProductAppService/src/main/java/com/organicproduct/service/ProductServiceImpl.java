package com.organicproduct.service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.organicproduct.exception.InvalidProductException;
import com.organicproduct.model.Product;

@Service
public class ProductServiceImpl implements IProductService {
	
	private static List<Product> productList = new ArrayList<Product>();	  
	
	public ProductServiceImpl() {
		populateProducts();
	}
	
	public static List<Product> getProductList() {
		return productList;
	}

	public static void setProductList(List<Product> productList) {
		ProductServiceImpl.productList = productList;
	}

	@Override
	public Product addProduct(Product product) throws InvalidProductException {
		if (product == null) {
			throw new InvalidProductException("Product cannot be null");
		}
		
		// Check if product with same ID already exists
		boolean exists = productList.stream()
			.anyMatch(p -> p.getProductId().equals(product.getProductId()));
		
		if (exists) {
			throw new InvalidProductException("Product with ID " + product.getProductId() + " already exists");
		}
		
		productList.add(product);
		return product;
	}
	
	public Product getProduct(Product product) {
		return productList.stream()
			.filter(p -> p.getProductId().equals(product.getProductId()))
			.findFirst()
			.orElse(null);
	}
	
	@Override
	public Product updateProductQuantity(String productId, int quantity) throws InvalidProductException {
		if (productId == null || productId.trim().isEmpty()) {
			throw new InvalidProductException("Product ID cannot be null or empty");
		}
		
		if (quantity < 0) {
			throw new InvalidProductException("Quantity cannot be negative");
		}
		
		Product product = productList.stream()
			.filter(p -> p.getProductId().equals(productId))
			.findFirst()
			.orElseThrow(() -> new InvalidProductException("Product with ID " + productId + " not found"));
		
		product.setQuantity(quantity);
		return product;
	}

	@Override
	public List<Product> viewOrganicProduct(String productType) {
		if (productType == null || productType.trim().isEmpty()) {
			return new ArrayList<>();
		}
		
		return productList.stream()
			.filter(p -> productType.equalsIgnoreCase(p.getProductType()))
			.collect(Collectors.toList());
	}

	@Override
	public List<Product> viewAllProduct() {
		return new ArrayList<>(productList);
	}
	
	public void populateProducts() {
		// Sample products for testing
		productList.add(new Product("AP101", "OrganicManure", 125, 50, "Organic"));
		productList.add(new Product("AP102", "DAP", 75, 35, "NonOrganic"));
		productList.add(new Product("AP103", "Seaweed", 50, 35, "Organic"));
		productList.add(new Product("AP104", "AmoniumSulphate", 100, 35, "NonOrganic"));
		productList.add(new Product("AP105", "Urea", 50, 25, "NonOrganic"));
		productList.add(new Product("AP106", "Biovita", 45, 50, "Organic"));
		productList.add(new Product("AP107", "NitroPhosphate", 50, 55, "NonOrganic"));
		productList.add(new Product("AP108", "Maxicrop", 45, 45, "Organic"));
		productList.add(new Product("AP109", "DiammoniumPhosphate", 125, 25, "NonOrganic"));
	}
}