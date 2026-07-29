package com.evchargeops.backend.repository;

import com.evchargeops.backend.model.Invoice;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface InvoiceRepository extends JpaRepository<Invoice, Long> {

    @Query("""
            SELECT invoice
            FROM Invoice invoice
            JOIN FETCH invoice.user
            JOIN FETCH invoice.unit
            ORDER BY invoice.id
            """)
    List<Invoice> findAllWithUserAndUnit();

    @Query("""
            SELECT invoice
            FROM Invoice invoice
            JOIN FETCH invoice.user
            JOIN FETCH invoice.unit
            WHERE invoice.id = :id
            """)
    Optional<Invoice> findByIdWithUserAndUnit(Long id);
}