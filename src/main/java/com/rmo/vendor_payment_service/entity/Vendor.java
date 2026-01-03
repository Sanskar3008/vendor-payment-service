package com.rmo.vendor_payment_service.entity;



import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Entity
@Getter
@Setter
public class Vendor {

    @Id
    @GeneratedValue
    private UUID id;

    private String vendorName;

    private String vendorCode;

    private String contactNumber;

    private boolean isActive = true;
}
