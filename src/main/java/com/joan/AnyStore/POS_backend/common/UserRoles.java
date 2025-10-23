package com.joan.AnyStore.POS_backend.common;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum UserRoles {
    CASHIER("Cashier"),
    MANAGER("Manager");

    private final String description;
}
