package com.example.Planets;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Entry point for the Planets Spring Boot application.
 * Responsible for bootstrapping and launching the
 * Spring application context.
 */
@SpringBootApplication
public class PlanetsApplication {

	/**
	 * Starts the Planets application.
	 *
	 * <p>Spring Boot uses this method to launch the application,
	 * initialize the Spring framework, and make all application
	 * features available.</p>
	 *
	 * @param args command-line arguments passed to the application
	 */
	public static void main(String[] args) {
		SpringApplication.run(PlanetsApplication.class, args);
	}

}
