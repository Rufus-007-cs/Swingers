package com.Swingers.Backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(
		scanBasePackages = {
				"com.Swingers.Backend",
				"user_management"
		}
)
@EntityScan(basePackages = {
		"user_management.models"
})
@EnableJpaRepositories(basePackages = {
		"user_management.repositories"
})
public class BackendApplication {

	public static void main(String[] args) {
		SpringApplication.run(BackendApplication.class, args);
	}

}
