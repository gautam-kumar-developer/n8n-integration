package com.example.n8n;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class N8nApplication {

	public static void main(String[] args) {
		SpringApplication.run(N8nApplication.class, args);
	}

}
