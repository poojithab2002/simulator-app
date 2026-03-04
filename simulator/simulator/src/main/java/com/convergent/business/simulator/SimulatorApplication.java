package com.convergent.business.simulator;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import com.convergent.business.simulator.game.model.User;
import com.convergent.business.simulator.repo.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.*;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class SimulatorApplication {

	public static void main(String[] args) {
		SpringApplication.run(SimulatorApplication.class, args);
	}


	@Bean
	CommandLineRunner seed(UserRepository userRepo, PasswordEncoder encoder) {
		return args -> userRepo.findByUsername("demo").orElseGet(() ->
				userRepo.save(User.builder()
						.username("demo")
						.passwordHash(encoder.encode("demo123"))
						.build())
		);
	}

}
