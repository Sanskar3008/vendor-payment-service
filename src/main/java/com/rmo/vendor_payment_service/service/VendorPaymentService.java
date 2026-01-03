package com.rmo.vendor_payment_service.service;



import com.rmo.vendor_payment_service.dto.request.CreateVendorPaymentRequestDto;
import com.rmo.vendor_payment_service.dto.request.CreateVendorRequestDto;
import com.rmo.vendor_payment_service.dto.request.VendorDetailsDto;
import com.rmo.vendor_payment_service.dto.response.PrintVendorPaymentResponseDto;
import com.rmo.vendor_payment_service.entity.Vendor;
import com.rmo.vendor_payment_service.entity.VendorMoneyOrder;
import com.rmo.vendor_payment_service.entity.VendorPaymentTransaction;
import com.rmo.vendor_payment_service.enums.MoneyOrderStatus;
import com.rmo.vendor_payment_service.enums.VendorPaymentStatus;
import com.rmo.vendor_payment_service.exception.BusinessException;
import com.rmo.vendor_payment_service.repository.VendorMoneyOrderRepository;
import com.rmo.vendor_payment_service.repository.VendorPaymentTransactionRepository;
import com.rmo.vendor_payment_service.repository.VendorRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class VendorPaymentService {

    private final VendorRepository vendorRepo;
    private final VendorPaymentTransactionRepository txRepo;
    private final VendorMoneyOrderRepository moRepo;
    private final AgentLimitClient agentLimitClient;

    @Value("${vendor.serial-prefix}")
    private String serialPrefix;

    @Value("${vendor.per-check-limit}")
    private BigDecimal perCheckLimit;


    public Vendor createVendor(CreateVendorRequestDto req) {

        Vendor vendor = new Vendor();
        vendor.setVendorName(req.getVendorName());
        vendor.setVendorCode(req.getVendorCode());
        vendor.setContactNumber(req.getContactNumber());
        vendor.setActive(true);

        return vendorRepo.save(vendor);
    }



    // ------------------------------------------------
    // SEARCH VENDOR
    // ------------------------------------------------
    public List<Vendor> searchVendors(String name, String contact) {
        return vendorRepo
                .findByVendorNameContainingIgnoreCaseOrContactNumberContaining(
                        name, contact
                );
    }

    // ------------------------------------------------
    // CREATE VENDOR PAYMENT (INIT)
    // ------------------------------------------------
    public UUID create(CreateVendorPaymentRequestDto req,
                       UUID agentId,
                       UUID operatorId) {

        if (req.getAmount().compareTo(perCheckLimit) > 0) {
            throw new BusinessException("PER_CHECK_LIMIT_EXCEEDED");
        }

        Vendor vendor;

        if (req.getVendorId() != null) {
            vendor = vendorRepo.findById(req.getVendorId())
                    .orElseThrow(() -> new BusinessException("Vendor not found"));
        } else if (req.getVendorDetails() != null) {

            VendorDetailsDto d = req.getVendorDetails();
            vendor = new Vendor();
            vendor.setVendorName(d.getVendorName());
            vendor.setContactNumber(d.getContactNumber());
            vendor.setActive(true);

            vendorRepo.save(vendor);

        } else {
            throw new BusinessException("VendorId or VendorDetails required");
        }

        // 🔐 Validate Agent Limit (NO CONSUME)
        agentLimitClient.validateLimit(agentId, req.getAmount());

        VendorPaymentTransaction tx = new VendorPaymentTransaction();
        tx.setAgentId(agentId);
        tx.setOperatorId(operatorId);
        tx.setVendorId(vendor.getId());
        tx.setAmount(req.getAmount());
        tx.setStatus(VendorPaymentStatus.INIT);
        tx.setCreatedAt(LocalDateTime.now());

        txRepo.save(tx);

        return tx.getId();
    }

    // ------------------------------------------------
    // PRINT VENDOR PAYMENT
    // ------------------------------------------------
    public PrintVendorPaymentResponseDto print(UUID transactionId,
                                               UUID agentId) {

        VendorPaymentTransaction tx = txRepo.findById(transactionId)
                .orElseThrow(() -> new BusinessException("Transaction not found"));

        if (tx.getStatus() != VendorPaymentStatus.INIT) {
            throw new BusinessException("Invalid transaction state");
        }

        VendorMoneyOrder mo = new VendorMoneyOrder();
        mo.setTransactionId(transactionId);
        mo.setAmount(tx.getAmount());
        mo.setSerialNumber(
                serialPrefix + System.currentTimeMillis()
        );
        mo.setStatus(MoneyOrderStatus.PRINTED);

        moRepo.save(mo);

        tx.setStatus(VendorPaymentStatus.PRINTED);

        // 🔥 Consume agent limit ONLY AFTER PRINT
        agentLimitClient.consumeLimit(agentId, tx.getAmount());

        return new PrintVendorPaymentResponseDto(
                transactionId,
                mo.getSerialNumber(),
                mo.getAmount()
        );
    }
}
