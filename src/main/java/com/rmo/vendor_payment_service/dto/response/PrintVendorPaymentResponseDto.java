package com.rmo.vendor_payment_service.dto.response;


import lombok.AllArgsConstructor;
import lombok.Getter;

import java.math.BigDecimal;
import java.util.UUID;

@Getter
@AllArgsConstructor
public class PrintVendorPaymentResponseDto {

    private UUID transactionId;
    private String serialNumber;
    private BigDecimal amount;
}
