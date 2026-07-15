package com.example.KoalaShop;

import org.springframework.boot.SpringApplication;

public class TestKoalaShopApplication {

	public static void main(String[] args) {
		SpringApplication.from(KoalaShopApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
