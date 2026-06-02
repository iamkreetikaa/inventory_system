package com.kritika.inventorysystem.config;

import com.kritika.inventorysystem.model.EntityStatus;
import com.kritika.inventorysystem.model.User;
import com.kritika.inventorysystem.model.UserStatus;
import com.kritika.inventorysystem.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DevUserSeeder {

    @Bean
    CommandLineRunner seedOneUser(UserRepository userRepository) {
        return args -> {
            String email = "admin@example.com";
            if (userRepository.existsByEmail(email)) {
                return;
            }

            User u = new User();
            u.setName("Admin");
            u.setEmail(email);
            u.setMobileNo("9800000000");
            u.setStatus(UserStatus.ACTIVE);
            u.setPassword("admin123");

            userRepository.save(u);
        };
    }
}

