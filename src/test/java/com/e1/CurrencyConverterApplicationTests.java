package com.e1;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class CurrencyConverterApplicationTests {

	@Test
	void contextLoads() {
	}

	@Test
	void mainMethodTest() {
		CurrencyConverterApplication.main(new String[] { "--server.port=0" });
	}

}

