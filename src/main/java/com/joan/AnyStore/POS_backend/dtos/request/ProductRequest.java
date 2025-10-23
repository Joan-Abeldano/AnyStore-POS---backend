package com.joan.AnyStore.POS_backend.dtos.request;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ProductRequest {
    private String sku;
    private String name;
    private String description;
    private String category;
    private Double purchasePrice;
    private Double sellingPrice;
    private Integer quantityInStock;
    private Boolean taxable;
    private String barCode;
    private Boolean isActive;
}
