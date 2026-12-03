package com.example.product;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.springframework.beans.factory.annotation.Autowired;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import com.example.product.Model.Product;
import com.example.product.Repository.ProductRepository;

@SpringBootTest
class ProductApplicationTests {

	@Autowired
	private ProductRepository repository;

	@Test
	@Transactional
	void savesProductWithGeneratedId() {
		Product product = new Product(null, "Test product", "Test category", "Test brand",
				1.0, 1, null, true);

		Product savedProduct = repository.save(product);
		repository.flush();

		assertNotNull(savedProduct.getId());
	}

}
