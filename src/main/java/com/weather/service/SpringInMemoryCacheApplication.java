package com.weather.service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class SpringInMemoryCacheApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringInMemoryCacheApplication.class, args);
	}

}
