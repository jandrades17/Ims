package edu.unimagdalena.Ims;

import org.springframework.boot.SpringApplication;

public class TestImsApplication {

	public static void main(String[] args) {
		SpringApplication.from(ImsApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
