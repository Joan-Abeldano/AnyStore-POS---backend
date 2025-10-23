package com.joan.AnyStore.POS_backend.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "payments")
public class Payment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "sale_id")
    private Long saleId;
    @Column(name = "payment_type")
    private String paymentType;
    @Column(name = "amount_tendered")
    private Double amountTendered;
    @Column(name = "change_given")
    private Double changeGiven;
    @Column(name = "card_last_4")
    private String cardLast4;
    @Column(name = "authorization_code")
    private String authorizationCode;
}
