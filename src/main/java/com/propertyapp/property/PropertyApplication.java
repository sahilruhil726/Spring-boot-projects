package com.propertyapp.property;

import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.propertyapp.property.entity.AppUser;
import com.propertyapp.property.rep.AppUserRepository;

@SpringBootApplication(scanBasePackages = "com.propertyapp.*")
public class PropertyApplication {
	private static final Logger LOG = LoggerFactory.getLogger(PropertyApplication.class);
	public static void main(String[] args) {
		SpringApplication.run(PropertyApplication.class, args);
	}
	@Bean
	public CommandLineRunner initAdmin(AppUserRepository repo, PasswordEncoder encoder) {
	    return args -> {
	        Optional<AppUser> existingAdmin = repo.findByUsername("snsrohtak@gmail.com");
	        
	        if (!existingAdmin.isPresent()) {
	            AppUser admin = new AppUser();
	            admin.setUsername("snsrohtak@gmail.com");
	            admin.setPassword(encoder.encode("admin123"));
	            admin.setRole("ADMIN");
	            admin.setApproved(true);
	            admin.setMobilenumber("8379804159");
	            repo.save(admin);
	            LOG.info("Admin user created with username: snsrohtak@gmail.com");
	        } else {
	        	 LOG.info("Admin user already exists with username: snsrohtak@gmail.com");
	        }
	    };
	}
}