package com.anirudh.Noted;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication(scanBasePackages = "com.anirudh")
@EnableDiscoveryClient
@EnableFeignClients
public class NotedApplication {

	public static void main(String[] args) {
		SpringApplication.run(NotedApplication.class, args);
	}

}
