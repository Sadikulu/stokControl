package com.stock.service;

import com.stock.constants.Constants;
import com.stock.exception.ResourceNotFoundException;
import com.stock.model.Role;
import com.stock.model.enums.RoleType;
import com.stock.repository.RoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RoleService {

    @Autowired
    private final RoleRepository roleRepository;

    public Role findByRoleName(RoleType roleType) {

        return roleRepository.findByName(roleType).orElseThrow(()->
                new ResourceNotFoundException(String.format(
                        Constants.ROLE_NOT_FOUND, roleType.name())));

    }
}
