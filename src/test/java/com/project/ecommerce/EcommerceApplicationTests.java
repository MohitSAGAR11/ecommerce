package com.project.ecommerce;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = "MONGODB_URI=mongodb://localhost:27017")
class EcommerceApplicationTests {

	@Test
	void contextLoads() {
	}

}
