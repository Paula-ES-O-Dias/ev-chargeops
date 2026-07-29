package com.evchargeops.backend.repository;

import com.evchargeops.backend.model.InvoiceItem;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface InvoiceItemRepository
        extends JpaRepository<InvoiceItem, Long> {

    Optional<InvoiceItem> findByChargingSessionId(
            Long chargingSessionId
    );

    List<InvoiceItem> findAllByInvoiceId(
            Long invoiceId
    );

}