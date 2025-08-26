package com.HMS.HealthCare;

import java.util.Set;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.HMS.HealthCare.entity.User;
import com.HMS.HealthCare.enumm.Role;
import com.HMS.HealthCare.enumm.RoleName;
import com.HMS.HealthCare.repository.UserRepository;
import com.HMS.HealthCare.repository.UserRoles;

@SpringBootApplication
public class HealthCareApplication {

	public static void main(String[] args) {
		SpringApplication.run(HealthCareApplication.class, args);
	}
@Bean
CommandLineRunner initAdmin(UserRepository userRepo, UserRoles roleRepo, PasswordEncoder encoder) {
    return args -> {
        // Ensure all roles exist in DB
        for (RoleName roleName : RoleName.values()) {
            roleRepo.findByName(roleName).orElseGet(() -> {
                Role newRole = new Role();
                newRole.setName(roleName);
                return roleRepo.save(newRole);
            });
        }

        // Ensure default admin exists
        if (userRepo.findByUsername("admin").isEmpty()) {
            Role adminRole = roleRepo.findByName(RoleName.ADMIN).get();

            User admin = new User();
            admin.setUsername("admin");
            admin.setPassword(encoder.encode("admin123"));
            admin.setRoles(Set.of(adminRole));
            userRepo.save(admin);

            System.out.println("✅ Admin user created: username=admin, password=admin123");
        }
    };
}
}
