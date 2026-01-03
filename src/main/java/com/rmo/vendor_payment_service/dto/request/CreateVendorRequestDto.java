package com.rmo.vendor_payment_service.dto.request;



import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateVendorRequestDto {

    private String vendorName;
    private String vendorCode;     // optional
    private String contactNumber;
}
