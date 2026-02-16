package com.cesde.testinglab;

import org.junit.jupiter.api.Test;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.test.context.SpringBootTest;


public class TestTestinglabApplication {


	public static void main(String[] args) {
		SpringApplication.from(TestinglabApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
