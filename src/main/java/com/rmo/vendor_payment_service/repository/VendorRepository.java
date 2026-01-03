package com.rmo.vendor_payment_service.repository;



import com.rmo.vendor_payment_service.entity.Vendor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface VendorRepository extends JpaRepository<Vendor, UUID> {
    List<Vendor> findByVendorNameContainingIgnoreCaseOrContactNumberContaining(String name, String contact);
}
