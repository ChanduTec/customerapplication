package com.customer.info.customerapplication;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication(exclude = {
		org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration.class
})
@EnableFeignClients
public class CustomerapplicationApplication {

	public static void main(String[] args) {

		SpringApplication.run(CustomerapplicationApplication.class, args);
		System.out.println("Welcome to the Customer Application");
	}

}
