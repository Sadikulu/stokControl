package com.stock.model.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Getter
public enum RoleType {

    ROLE_USER("User"),
    ROLE_ADMIN("Admin");

    private String name;

    private RoleType(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

