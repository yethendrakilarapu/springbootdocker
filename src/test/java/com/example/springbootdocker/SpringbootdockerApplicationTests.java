package com.example.springbootdocker;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class SpringbootdockerApplicationTests {

	@Test
	void contextLoads() {
		System.out.println("Inside conextLoads test method");
	}

	@Test
	void testMethod() {
		System.out.println( " This is a dummy test method ");
	}

}
