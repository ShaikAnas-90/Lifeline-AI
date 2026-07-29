package com.lifelineai.config;

import java.time.OffsetDateTime;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.lifelineai.model.entity.Role;
import com.lifelineai.repository.RoleRepository;

@Component
public class DataSeeder implements CommandLineRunner {

    private final RoleRepository roleRepository;

    public DataSeeder(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    @Override
    public void run(String... args) {
        seedRole("USER", "Standard application user");
        seedRole("ADMIN", "Administrative operator");
        seedRole("SUPPORT", "Support and emergency operations user");
    }

    private void seedRole(String name, String description) {
        if (roleRepository.findByName(name).isPresent()) {
            return;
        }
        Role role = new Role();
        role.setName(name);
        role.setDescription(description);
        role.setCreatedAt(OffsetDateTime.now());
        roleRepository.save(role);
    }
}
