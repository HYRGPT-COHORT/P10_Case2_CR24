package com.deloitte.its;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

@EnableDiscoveryClient
@EnableFeignClients
@SpringBootApplication
/**
 * Represents ProjectServiceApplication.
 */
public class ProjectServiceApplication {

	/**
	 * Application entry point.
	 * @param args parameter
	 */
	public static void main(String[] args) {
		SpringApplication.run(ProjectServiceApplication.class, args);
	}

}
