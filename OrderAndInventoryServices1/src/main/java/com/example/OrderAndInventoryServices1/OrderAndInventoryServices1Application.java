package com.example.OrderAndInventoryServices1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@EnableFeignClients
@SpringBootApplication
public class OrderAndInventoryServices1Application {

	public static void main(String[] args) {
		SpringApplication.run(OrderAndInventoryServices1Application.class, args);
	}

}
