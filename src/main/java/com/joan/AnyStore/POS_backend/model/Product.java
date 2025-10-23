package com.joan.AnyStore.POS_backend.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "products")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "sku", unique = true, nullable = false)
    private String sku;
    @Column(name = "name")
    private String name;
    @Column(name = "description")
    private String description;
    @Column(name = "category")
    private String category;
    @Column(name = "purchase_price")
    private Double purchasePrice;
    @Column(name = "selling_price")
    private Double sellingPrice;
    @Column(name = "quantity_in_stock")
    private Integer quantityInStock;
    @Column(name = "taxable")
    private Boolean taxable;
    @Column(name = "bar_code", unique = true, nullable = false)
    private String barCode;
    @Column(name = "is_active")
    private Boolean isActive;
}
