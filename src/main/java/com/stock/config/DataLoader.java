package com.stock.config;

import com.stock.model.Role;
import com.stock.model.enums.RoleType;
import com.stock.repository.RoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {
    private final RoleRepository roleRepository;

    @Override
    public void run(String... args) throws Exception {
        Role role1 = Role.builder().id(1).name(RoleType.ROLE_USER).build();
        Role role2 = Role.builder().id(2).name(RoleType.ROLE_ADMIN).build();

        roleRepository.save(role1);
        roleRepository.save(role2);
    }
}
