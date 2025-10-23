package com.joan.AnyStore.POS_backend.common;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum PaymentTypes {
    CASH("Cash"),
    CARD("Card");

    private final String description;
}
