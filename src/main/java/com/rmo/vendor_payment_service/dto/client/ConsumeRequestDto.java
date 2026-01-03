package com.rmo.vendor_payment_service.dto.client;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Setter
@Getter
public class ConsumeRequestDto {
    private BigDecimal amount;
}
