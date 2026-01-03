package com.rmo.vendor_payment_service.entity;



import com.rmo.vendor_payment_service.enums.VendorPaymentStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Getter
@Setter
public class VendorPaymentTransaction {

    @Id
    @GeneratedValue
    private UUID id;

    private UUID agentId;
    private UUID operatorId;

    private UUID vendorId;

    private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    private VendorPaymentStatus status = VendorPaymentStatus.INIT;

    private LocalDateTime createdAt = LocalDateTime.now();
}

