package dev.tumit.modemo;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ModemoApplication implements CommandLineRunner {

	@Value("${gold.api.token}")
	private String goldApiToken;

	static void main(String[] args) {
		SpringApplication.run(ModemoApplication.class, args);
	}

	@Override
	public void run(String... args) {
		System.out.println("gold.api.token: " + goldApiToken);
	}
}
