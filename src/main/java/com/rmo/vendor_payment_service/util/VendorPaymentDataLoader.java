package com.rmo.vendor_payment_service.util;



import com.rmo.vendor_payment_service.entity.Vendor;
import com.rmo.vendor_payment_service.entity.VendorMoneyOrder;
import com.rmo.vendor_payment_service.entity.VendorPaymentTransaction;
import com.rmo.vendor_payment_service.enums.MoneyOrderStatus;
import com.rmo.vendor_payment_service.enums.VendorPaymentStatus;
import com.rmo.vendor_payment_service.repository.VendorMoneyOrderRepository;
import com.rmo.vendor_payment_service.repository.VendorPaymentTransactionRepository;
import com.rmo.vendor_payment_service.repository.VendorRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Configuration
public class VendorPaymentDataLoader {

    @Bean
    CommandLineRunner loadVendorPaymentData(
            VendorRepository vendorRepository,
            VendorPaymentTransactionRepository transactionRepository,
            VendorMoneyOrderRepository moneyOrderRepository
    ) {
        return args -> {

            // ============================
            // SAMPLE IDS (MATCH JWT)
            // ============================
            UUID agentId =
                    UUID.fromString("11111111-1111-1111-1111-111111111111");

            UUID operatorId =
                    UUID.fromString("22222222-2222-2222-2222-222222222222");

            // ============================
            // CREATE VENDOR
            // ============================
            Vendor vendor = new Vendor();
            vendor.setVendorName("ABC Supplies");
            vendor.setVendorCode("VEND-001");
            vendor.setContactNumber("9999999999");
            vendor.setActive(true);

            vendorRepository.save(vendor);

            // ============================
            // CREATE TRANSACTION
            // ============================
            VendorPaymentTransaction txn = new VendorPaymentTransaction();
            txn.setAgentId(agentId);
            txn.setOperatorId(operatorId);
            txn.setVendorId(vendor.getId());
            txn.setAmount(new BigDecimal("25000"));
            txn.setStatus(VendorPaymentStatus.INIT);
            txn.setCreatedAt(LocalDateTime.now());

            transactionRepository.save(txn);

            // ============================
            // CREATE MONEY ORDER
            // ============================
            VendorMoneyOrder moneyOrder = new VendorMoneyOrder();
            moneyOrder.setTransactionId(txn.getId());
            moneyOrder.setSerialNumber("VPWU100001");
            moneyOrder.setAmount(new BigDecimal("25000"));
            moneyOrder.setStatus(MoneyOrderStatus.INIT);

            moneyOrderRepository.save(moneyOrder);

            System.out.println("✅ Vendor Payment sample data loaded");
        };
    }
}
