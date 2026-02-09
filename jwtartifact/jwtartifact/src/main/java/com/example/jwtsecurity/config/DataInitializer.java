package com.example.jwtsecurity.config;

import com.example.jwtsecurity.entity.*;
import com.example.jwtsecurity.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Set;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private RoleRepository roleRepo;

    @Autowired
    private PasswordEncoder encoder;

    @Override
    public void run(String... args) {

        if (roleRepo.count() == 0) {

            Role userRole = roleRepo.save(
                    new Role(null, "ROLE_USER"));

            Role adminRole = roleRepo.save(
                    new Role(null, "ROLE_ADMIN"));

            User user = new User();
            user.setUsername("user");
            user.setPassword(encoder.encode("1234"));
            user.setRoles(Set.of(userRole));

            User admin = new User();
            admin.setUsername("admin");
            admin.setPassword(encoder.encode("1234"));
            admin.setRoles(Set.of(adminRole));

            userRepo.save(user);
            userRepo.save(admin);
        }
    }
}
