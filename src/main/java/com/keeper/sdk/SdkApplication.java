package com.keeper.sdk;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = {"com.keeper.sdk"})
public class SdkApplication {

	public static void main(String[] args) {
		SpringApplication.run(SdkApplication.class, args);
	}

}
