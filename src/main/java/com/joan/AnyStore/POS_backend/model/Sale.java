package com.joan.AnyStore.POS_backend.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "sales")
public class Sale {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "timestamp")
    private LocalDateTime timestamp;
    @Column(name = "total_amount")
    private Double totalAmount;
    @Column(name = "tax_amount")
    private Double taxAmount;
    @Column(name = "payment_method")
    private String paymentMethod;
    @Column(name = "status")
    private String status;
    @Column(name = "employee_id")
    private Long employeeId;
}
