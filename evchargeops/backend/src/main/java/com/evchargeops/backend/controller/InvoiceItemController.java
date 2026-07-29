package com.evchargeops.backend.controller;

import com.evchargeops.backend.dto.invoiceitem.CreateInvoiceItemRequest;
import com.evchargeops.backend.dto.invoiceitem.InvoiceItemResponse;
import com.evchargeops.backend.dto.invoiceitem.UpdateInvoiceItemRequest;
import com.evchargeops.backend.mapper.InvoiceItemMapper;
import com.evchargeops.backend.model.InvoiceItem;
import com.evchargeops.backend.service.InvoiceItemService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/invoice-items")
@Validated
public class InvoiceItemController {

    private final InvoiceItemService invoiceItemService;

    public InvoiceItemController(
            InvoiceItemService invoiceItemService
    ) {
        this.invoiceItemService = invoiceItemService;
    }

    @PostMapping
    public ResponseEntity<InvoiceItemResponse> create(
            @Valid
            @RequestBody
            CreateInvoiceItemRequest request
    ) {

        InvoiceItem invoiceItem = new InvoiceItem();

        invoiceItem.setDescription(
                request.description()
        );

        invoiceItem.setQuantity(
                request.quantity()
        );

        invoiceItem.setUnitPrice(
                request.unitPrice()
        );

        InvoiceItem savedItem =
                invoiceItemService.create(
                        invoiceItem,
                        request.invoiceId(),
                        request.chargingSessionId()
                );

        InvoiceItemResponse response =
                InvoiceItemMapper.toResponse(savedItem);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @GetMapping
    public ResponseEntity<List<InvoiceItemResponse>> findAll() {

        List<InvoiceItemResponse> response =
                invoiceItemService
                        .findAll()
                        .stream()
                        .map(InvoiceItemMapper::toResponse)
                        .toList();

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<InvoiceItemResponse> findById(

            @PathVariable
            @Positive(message = "O ID do item deve ser maior que zero.")
            Long id
    ) {

        InvoiceItem invoiceItem =
                invoiceItemService.findById(id);

        return ResponseEntity.ok(
                InvoiceItemMapper.toResponse(invoiceItem)
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<InvoiceItemResponse> update(

            @PathVariable
            @Positive(message = "O ID do item deve ser maior que zero.")
            Long id,

            @Valid
            @RequestBody
            UpdateInvoiceItemRequest request
    ) {

        InvoiceItem invoiceItem = new InvoiceItem();

        invoiceItem.setDescription(
                request.description()
        );

        invoiceItem.setQuantity(
                request.quantity()
        );

        invoiceItem.setUnitPrice(
                request.unitPrice()
        );

        InvoiceItem updatedItem =
                invoiceItemService.update(
                        id,
                        invoiceItem,
                        request.invoiceId(),
                        request.chargingSessionId()
                );

        return ResponseEntity.ok(
                InvoiceItemMapper.toResponse(updatedItem)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(

            @PathVariable
            @Positive(message = "O ID do item deve ser maior que zero.")
            Long id
    ) {

        invoiceItemService.delete(id);

        return ResponseEntity.noContent().build();
    }

}