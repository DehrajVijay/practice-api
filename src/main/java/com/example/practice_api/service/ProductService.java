package com.example.practice_api.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.practice_api.Product;
import com.example.practice_api.ProductRepository;
import java.util.List;

@Service
public class ProductService {

	@Autowired
	private ProductRepository repository;

	public List<Product> getAllProducts() {
		return repository.findAll();
	}

	public Product saveProduct(Product product) {
		// Business Logic: Prevent negative prices
		if (product.getPrice() < 0) {
			throw new RuntimeException("Price cannot be negative!");
		}
		return repository.save(product);
	}

	public Product getProductById(Long id) {
		return repository.findById(id).orElse(null);
	}
}