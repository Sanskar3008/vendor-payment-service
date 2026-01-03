package com.rmo.vendor_payment_service.dto.request;



import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.UUID;

@Getter
@Setter
public class CreateVendorPaymentRequestDto {

    private UUID vendorId;

    private VendorDetailsDto vendorDetails;

    private BigDecimal amount;
}
