package com.evchargeops.backend.service;

import com.evchargeops.backend.exception.ResourceNotFoundException;
import com.evchargeops.backend.model.Invoice;
import com.evchargeops.backend.model.InvoiceStatus;
import com.evchargeops.backend.model.Unit;
import com.evchargeops.backend.model.User;
import com.evchargeops.backend.repository.InvoiceRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
public class InvoiceService {

    private final InvoiceRepository repository;
    private final UserService userService;
    private final UnitService unitService;

    public InvoiceService(
            InvoiceRepository repository,
            UserService userService,
            UnitService unitService
    ) {
        this.repository = repository;
        this.userService = userService;
        this.unitService = unitService;
    }

    @Transactional
    public Invoice create(
            Invoice invoice,
            Long userId,
            Long unitId
    ) {

        User user =
                userService.findById(userId);

        Unit unit =
                unitService.findEntityById(unitId);

        invoice.setUser(user);
        invoice.setUnit(unit);
        invoice.setStatus(InvoiceStatus.PENDING);
        invoice.setTotalAmount(BigDecimal.ZERO);

        return repository.save(invoice);
    }

    @Transactional(readOnly = true)
    public Invoice findEntityById(Long id) {

        return repository
                .findByIdWithUserAndUnit(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Fatura não encontrada."
                        )
                );
    }

    @Transactional(readOnly = true)
    public Invoice findById(Long id) {

        return findEntityById(id);
    }

    @Transactional(readOnly = true)
    public List<Invoice> findAll() {

        return repository.findAllWithUserAndUnit();
    }

    @Transactional
    public Invoice updateTotalAmount(
            Invoice invoice,
            BigDecimal totalAmount
    ) {

        invoice.setTotalAmount(totalAmount);

        return repository.save(invoice);
    }

    @Transactional
    public Invoice updateStatus(
            Long invoiceId,
            InvoiceStatus status
    ) {

        Invoice invoice =
                findEntityById(invoiceId);

        invoice.setStatus(status);

        return repository.save(invoice);
    }
}