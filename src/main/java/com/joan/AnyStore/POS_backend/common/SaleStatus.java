package com.joan.AnyStore.POS_backend.common;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum SaleStatus {
    COMPLETED("Completed"),
    VOIDED("Voided"),
    REFUNDED("Refunded");

    private final String description;
}
