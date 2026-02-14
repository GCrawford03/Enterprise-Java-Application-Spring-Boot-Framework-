package com.example.demo;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import com.example.demo.domain.InhousePart;
import com.example.demo.domain.Product;
import com.example.demo.repositories.InhousePartRepository;
import com.example.demo.repositories.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.Optional;


@SpringBootTest
class DemoApplicationTests {
	@Autowired
	private InhousePartRepository repo;
	@Autowired
	private ProductRepository productrepo;
	@Test
	void contextLoads() {
	}

	@Test
	void isInhouse(){
		InhousePart part = new InhousePart();

		part.setInv(5);
		part.setName("Test Part");
		part.setMinInv(1);
		part.setMaxInv(10);
		part.setInv(7);
		part.setPrice(10.00);
		part.setPartId(235333);

		repo.save(part);

		Optional<InhousePart> testPart = repo.findById(part.getId());
		if(testPart.get().getName() == "Test Part"){
			System.out.println("Assertion is equal to Test Part");
		} else{
			System.out.println("Assertion is NOT equal to Test Part");
		}

	}


	@Test
	void isProduct() {
		Product aProduct = new Product();
		aProduct.setInv(10);
		aProduct.setPrice(10.00);
		aProduct.setName("Test Product");

		productrepo.save(aProduct);

		Optional<Product> testProduct = productrepo.findById(aProduct.getId());

		if(testProduct.get().getName() == "Test Product"){
			System.out.println("Product Assert worked successfully");
		}
		else{
			System.out.println("Product Assert failed");
		}
	}
}
