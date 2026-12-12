package ru.arkhipov.FactoryEmployeeService.config;


import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.transaction.annotation.Transactional;

import ru.arkhipov.FactoryEmployeeService.entity.User;
import ru.arkhipov.FactoryEmployeeService.entity.Role;

import ru.arkhipov.FactoryEmployeeService.repository.UserRepository;
import ru.arkhipov.FactoryEmployeeService.repository.RoleRepository;


@Component
public class AdminInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    @Value("${app.admin.email}")
    private String adminEmail;

    @Value("${app.admin.password}")
    private String adminPassword;

    public AdminInitializer(
            UserRepository userRepository,
            RoleRepository roleRepository,
            PasswordEncoder passwordEncoder) {

        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    @Transactional
    public void run(String... args) {

        User existingUser = userRepository.findByEmail(adminEmail);

        if (existingUser != null) {

            boolean isAdmin = existingUser.getRoles().stream()
                    .anyMatch(role -> role.getName().equals("ROLE_ADMIN"));

            if (!isAdmin) {

                throw new IllegalStateException("Administrator email is already in use.");
            }

            return;
        }

        Role role = roleRepository.findByName("ROLE_ADMIN");

        if (role == null) {

            role = new Role();

            role.setName("ROLE_ADMIN");

            role = roleRepository.save(role);
        }

        User admin = new User();

        admin.setName("Admin Root");
        admin.setEmail(adminEmail);
        admin.setPassword(passwordEncoder.encode(adminPassword));
        admin.getRoles().add(role);

        userRepository.save(admin);
    }

}
