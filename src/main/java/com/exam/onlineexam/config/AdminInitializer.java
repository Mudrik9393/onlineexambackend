
package com.exam.onlineexam.config;

import com.exam.onlineexam.entity.Role;
import com.exam.onlineexam.entity.User;
import com.exam.onlineexam.repository.UserRepository;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class AdminInitializer {

    @Bean
    CommandLineRunner createAdmin(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {

        return args -> {

            String username = "admin";
            String email = "admin@onlineexam.com";

            if (!userRepository.existsByUsername(username)
                    && !userRepository.existsByEmail(email)) {

                User admin = new User();

                admin.setFullName("System Administrator");
                admin.setUsername(username);
                admin.setEmail(email);
                admin.setPassword(
                        passwordEncoder.encode("Admin@12345")
                );
                admin.setRole(Role.ADMIN);

                userRepository.save(admin);

                System.out.println("ADMIN ACCOUNT CREATED SUCCESSFULLY!");

            } else {
                System.out.println("ADMIN ACCOUNT ALREADY EXISTS.");
            }
        };
    }
}
