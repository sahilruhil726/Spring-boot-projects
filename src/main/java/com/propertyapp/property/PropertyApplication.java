package com.propertyapp.property;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.propertyapp.property.entity.AppUser;
import com.propertyapp.property.rep.AppUserRepository;


@SpringBootApplication(scanBasePackages = "com.propertyapp")
public class PropertyApplication {

	public static void main(String[] args) {
		SpringApplication.run(PropertyApplication.class, args);
	}
	 @Bean
	    public CommandLineRunner initAdmin(AppUserRepository repo, PasswordEncoder encoder) {
	        return args -> {
	            if (repo.findByUsername("vijay.chavan@clavrit.com").isEmpty()) {
	                AppUser admin = new AppUser();
	                admin.setUsername("vijay.chavan@clavrit.com");
	                admin.setPassword(encoder.encode("admin123"));
	                admin.setRole("ADMIN");
	                admin.setApproved(true);
	                repo.save(admin);
	            }
	        };
	 }

}
