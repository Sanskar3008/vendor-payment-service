package com.rmo.vendor_payment_service.controller;



import com.rmo.vendor_payment_service.dto.request.CreateVendorPaymentRequestDto;
import com.rmo.vendor_payment_service.dto.request.CreateVendorRequestDto;
import com.rmo.vendor_payment_service.dto.response.CreateVendorPaymentResponseDto;
import com.rmo.vendor_payment_service.dto.response.CreateVendorResponseDto;
import com.rmo.vendor_payment_service.dto.response.PrintVendorPaymentResponseDto;
import com.rmo.vendor_payment_service.entity.Vendor;
import com.rmo.vendor_payment_service.service.VendorPaymentService;
import com.rmo.vendor_payment_service.util.AuthUser;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/vendor-payments")
@RequiredArgsConstructor
public class VendorPaymentController {

    private final VendorPaymentService service;

    // ------------------------------------------------
    // 1. Search Vendor
    // ------------------------------------------------
    @GetMapping("/vendors/search")
    public List<Vendor> searchVendors(
            @RequestParam(required = false, defaultValue = "") String name,
            @RequestParam(required = false, defaultValue = "") String contact) {

        return service.searchVendors(name, contact);
    }
    // ------------------------------------------------
// 1A. Create Vendor
// ------------------------------------------------
    @PostMapping("/vendors")
    public CreateVendorResponseDto createVendor(
            @RequestBody CreateVendorRequestDto req) {

        Vendor vendor = service.createVendor(req);

        return new CreateVendorResponseDto(
                vendor.getId(),
                vendor.getVendorName(),
                vendor.getContactNumber(),
                vendor.isActive()
        );
    }


    // ------------------------------------------------
    // 2. Create Vendor Payment (INIT)
    // ------------------------------------------------
    @PostMapping
    public CreateVendorPaymentResponseDto create(
            @RequestBody CreateVendorPaymentRequestDto req,
            Authentication authentication) {

        AuthUser user = (AuthUser) authentication.getPrincipal();

        UUID txId = service.create(
                req,
                user.agentId(),
                user.operatorId()
        );

        return new CreateVendorPaymentResponseDto(
                txId,
                "INIT"
        );
    }

    // ------------------------------------------------
    // 3. Print Vendor Payment
    // ------------------------------------------------
    @PostMapping("/{transactionId}/print")
    public PrintVendorPaymentResponseDto print(
            @PathVariable UUID transactionId,
            Authentication authentication) {

        AuthUser user = (AuthUser) authentication.getPrincipal();

        return service.print(
                transactionId,
                user.agentId()
        );
    }
}
