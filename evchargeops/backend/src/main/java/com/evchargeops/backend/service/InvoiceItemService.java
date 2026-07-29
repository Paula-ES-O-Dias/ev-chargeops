package com.evchargeops.backend.service;

import com.evchargeops.backend.exception.DuplicateResourceException;
import com.evchargeops.backend.exception.ResourceNotFoundException;
import com.evchargeops.backend.model.ChargingSession;
import com.evchargeops.backend.model.Invoice;
import com.evchargeops.backend.model.InvoiceItem;
import com.evchargeops.backend.repository.InvoiceItemRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

@Service
public class InvoiceItemService {

    private final InvoiceItemRepository repository;
    private final InvoiceService invoiceService;
    private final ChargingSessionService chargingSessionService;

    public InvoiceItemService(
            InvoiceItemRepository repository,
            InvoiceService invoiceService,
            ChargingSessionService chargingSessionService
    ) {
        this.repository = repository;
        this.invoiceService = invoiceService;
        this.chargingSessionService = chargingSessionService;
    }

    @Transactional
    public InvoiceItem create(
            InvoiceItem invoiceItem,
            Long invoiceId,
            Long chargingSessionId
    ) {

        Invoice invoice =
                invoiceService.findEntityById(invoiceId);

        ChargingSession chargingSession =
                chargingSessionService.findEntityById(chargingSessionId);

        repository.findByChargingSessionId(chargingSessionId)
                .ifPresent(item -> {
                    throw new DuplicateResourceException(
                            "A sessão de recarga já está vinculada a um item de fatura."
                    );
                });

        invoiceItem.setInvoice(invoice);
        invoiceItem.setChargingSession(chargingSession);

        BigDecimal quantity = invoiceItem.getQuantity()
                .setScale(3, RoundingMode.HALF_UP);

        BigDecimal unitPrice = invoiceItem.getUnitPrice()
                .setScale(4, RoundingMode.HALF_UP);

        invoiceItem.setQuantity(quantity);
        invoiceItem.setUnitPrice(unitPrice);

        InvoiceItem savedItem =
                repository.save(invoiceItem);

        recalculateInvoiceTotal(invoice);

        return savedItem;
    }

    @Transactional(readOnly = true)
    public InvoiceItem findEntityById(Long id) {

        return repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Item da fatura não encontrado."
                        )
                );
    }

    @Transactional(readOnly = true)
    public InvoiceItem findById(Long id) {
        return findEntityById(id);
    }

    @Transactional(readOnly = true)
    public List<InvoiceItem> findAll() {
        return repository.findAll();
    }

    @Transactional
    public InvoiceItem update(
            Long id,
            InvoiceItem updatedData,
            Long invoiceId,
            Long chargingSessionId
    ) {

        InvoiceItem existingItem =
                findEntityById(id);

        Invoice previousInvoice =
                existingItem.getInvoice();

        Invoice newInvoice =
                invoiceService.findEntityById(invoiceId);

        ChargingSession newChargingSession =
                chargingSessionService.findEntityById(chargingSessionId);

        repository.findByChargingSessionId(chargingSessionId)
                .filter(item -> !item.getId().equals(id))
                .ifPresent(item -> {
                    throw new DuplicateResourceException(
                            "A sessão de recarga já está vinculada a outro item de fatura."
                    );
                });

        existingItem.setDescription(
                updatedData.getDescription()
        );

        BigDecimal quantity =
                updatedData.getQuantity()
                        .setScale(3, RoundingMode.HALF_UP);

        BigDecimal unitPrice =
                updatedData.getUnitPrice()
                        .setScale(4, RoundingMode.HALF_UP);

        existingItem.setQuantity(quantity);
        existingItem.setUnitPrice(unitPrice);

        existingItem.setInvoice(newInvoice);
        existingItem.setChargingSession(newChargingSession);

        InvoiceItem savedItem =
                repository.save(existingItem);

        recalculateInvoiceTotal(newInvoice);

        if (!previousInvoice.getId().equals(newInvoice.getId())) {
            recalculateInvoiceTotal(previousInvoice);
        }

        return savedItem;
    }

    @Transactional
    public void delete(Long id) {

        InvoiceItem item =
                findEntityById(id);

        Invoice invoice =
                item.getInvoice();

        repository.delete(item);

        recalculateInvoiceTotal(invoice);
    }

    private void recalculateInvoiceTotal(
            Invoice invoice
    ) {

        BigDecimal total = repository
                .findAllByInvoiceId(invoice.getId())
                .stream()
                .map(InvoiceItem::getTotalPrice)
                .reduce(
                        BigDecimal.ZERO,
                        BigDecimal::add
                );

        invoiceService.updateTotalAmount(
                invoice,
                total
        );
    }

}