package com.sanjib;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class GreetApiEurekaAdminZipkinServerV61Application {
	public static void main(String[] args) {
		SpringApplication.run(GreetApiEurekaAdminZipkinServerV61Application.class, args);
	}
}
