package com.rmo.vendor_payment_service.entity;


import com.rmo.vendor_payment_service.enums.MoneyOrderStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Getter
@Setter
public class VendorMoneyOrder {

    @Id
    @GeneratedValue
    private UUID id;

    private UUID transactionId;

    @Column(unique = true)
    private String serialNumber;

    private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    private MoneyOrderStatus status = MoneyOrderStatus.INIT;
}
