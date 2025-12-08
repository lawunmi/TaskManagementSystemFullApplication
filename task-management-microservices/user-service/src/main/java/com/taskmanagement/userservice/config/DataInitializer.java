package com.taskmanagement.userservice.config;

import com.taskmanagement.userservice.entity.Role;
import com.taskmanagement.userservice.repository.RoleRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataInitializer implements CommandLineRunner {

    private final RoleRepository roleRepository;

    @Override
    public void run(String... args) {
        initializeRoles();
    }

    private void initializeRoles() {
        log.info("Checking if roles need to be initialized...");

        if (roleRepository.count() == 0) {
            log.info("No roles found. Initializing default roles...");

            // Create ROLE_USER
            if (!roleRepository.existsByName(Role.RoleName.USER)) {
                roleRepository.save(Role.builder()
                        .name(Role.RoleName.USER)
                        .build());
                log.info("Created role: USER");
            }

            // Create ROLE_ADMIN
            if (!roleRepository.existsByName(Role.RoleName.ADMIN)) {
                roleRepository.save(Role.builder()
                        .name(Role.RoleName.ADMIN)
                        .build());
                log.info("Created role: ADMIN");
            }

            // Create ROLE_MANAGER
            if (!roleRepository.existsByName(Role.RoleName.MANAGER)) {
                roleRepository.save(Role.builder()
                        .name(Role.RoleName.MANAGER)
                        .build());
                log.info("Created role: MANAGER");
            }

            log.info("Roles initialized successfully. Total roles: {}", roleRepository.count());
        } else {
            log.info("Roles already initialized. Total roles: {}", roleRepository.count());
        }
    }
}