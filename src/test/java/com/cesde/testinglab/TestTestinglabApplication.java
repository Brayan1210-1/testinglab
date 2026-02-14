package com.cesde.testinglab;

import org.springframework.boot.SpringApplication;

public class TestTestinglabApplication {

	public static void main(String[] args) {
		SpringApplication.from(TestinglabApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
