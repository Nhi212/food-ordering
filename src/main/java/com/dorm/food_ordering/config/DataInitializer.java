package com.dorm.food_ordering.config;

import com.dorm.food_ordering.entity.Role;
import com.dorm.food_ordering.repository.RoleRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final RoleRepository roleRepository;

    public DataInitializer(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    @Override
    public void run(String... args) {

        createRole("ROLE_STUDENT");
        createRole("ROLE_SHOP_OWNER");
        createRole("ROLE_SHIPPER");
        createRole("ROLE_ADMIN");

    }

    private void createRole(String roleName) {

        if (roleRepository.findByName(roleName).isEmpty()) {

            Role role = new Role();
            role.setName(roleName);

            roleRepository.save(role);

            System.out.println(roleName + " created.");
        }

    }

}