package com.example.taxapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main entry point for the Nigerian Tax Estimator Application.
 *
 * This is a Spring Boot application that provides:
 * - Smart tax estimation (PAYE, VAT, CIT, crypto, etc.)
 * - Payroll module for companies
 * - AI-powered tax assistant
 * - Basic Open Banking integration stubs
 * - Marketplace for tax consultants
 *
 * Targeted at individuals, freelancers, SMEs and accountants in Nigeria.
 *
 * @author Richard
 * @since 2026
 */
@SpringBootApplication
public class TaxAppApplication {

	/**
	 * Launches the Spring Boot application.
	 *
	 * @param args command line arguments (not used in this app)
	 */
	public static void main(String[] args) {
		SpringApplication.run(TaxAppApplication.class, args);
	}
}