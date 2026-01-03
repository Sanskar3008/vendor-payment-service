package com.rmo.vendor_payment_service.repository;



import com.rmo.vendor_payment_service.entity.VendorPaymentTransaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface VendorPaymentTransactionRepository extends JpaRepository<VendorPaymentTransaction, UUID> {
}
