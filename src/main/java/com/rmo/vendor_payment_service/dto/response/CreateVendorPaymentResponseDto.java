package com.rmo.vendor_payment_service.dto.response;


import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.UUID;

@Getter
@AllArgsConstructor
public class CreateVendorPaymentResponseDto {

    private UUID transactionId;
    private String status;
}

