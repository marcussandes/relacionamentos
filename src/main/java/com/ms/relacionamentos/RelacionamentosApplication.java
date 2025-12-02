package com.ms.relacionamentos;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@EnableFeignClients
@SpringBootApplication
public class RelacionamentosApplication {

	public static void main(String[] args) {
		SpringApplication.run(RelacionamentosApplication.class, args);
	}

}
