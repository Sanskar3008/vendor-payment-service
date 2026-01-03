package com.rmo.vendor_payment_service.dto.response;



import java.util.UUID;

public record CreateVendorResponseDto(
        UUID vendorId,
        String vendorName,
        String contactNumber,
        boolean active
) {
}
