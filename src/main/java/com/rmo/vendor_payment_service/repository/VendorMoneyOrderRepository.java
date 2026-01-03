package com.rmo.vendor_payment_service.repository;



import com.rmo.vendor_payment_service.entity.VendorMoneyOrder;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface VendorMoneyOrderRepository extends JpaRepository<VendorMoneyOrder, UUID> {
    List<VendorMoneyOrder> findByTransactionId(UUID txId);
}
