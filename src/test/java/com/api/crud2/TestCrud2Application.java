package com.api.crud2;

import org.springframework.boot.SpringApplication;

public class TestCrud2Application {

	public static void main(String[] args) {
		SpringApplication.from(Crud2Application::main).with(TestcontainersConfiguration.class).run(args);
	}

}
