package com.evchargeops.backend.controller;

import com.evchargeops.backend.dto.invoice.CreateInvoiceRequest;
import com.evchargeops.backend.dto.invoice.InvoiceResponse;
import com.evchargeops.backend.mapper.InvoiceMapper;
import com.evchargeops.backend.model.Invoice;
import com.evchargeops.backend.service.InvoiceService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/invoices")
@Validated
public class InvoiceController {

    private final InvoiceService invoiceService;

    public InvoiceController(
            InvoiceService invoiceService
    ) {
        this.invoiceService = invoiceService;
    }

    @PostMapping
    public ResponseEntity<InvoiceResponse> create(
            @Valid
            @RequestBody
            CreateInvoiceRequest request
    ) {

        Invoice invoice = new Invoice();

        invoice.setReferenceMonth(
                request.referenceMonth()
        );

        invoice.setDueDate(
                request.dueDate()
        );

        Invoice savedInvoice =
                invoiceService.create(
                        invoice,
                        request.userId(),
                        request.unitId()
                );

        InvoiceResponse response =
                InvoiceMapper.toResponse(savedInvoice);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @GetMapping
    public ResponseEntity<List<InvoiceResponse>> findAll() {

        List<InvoiceResponse> response =
                invoiceService
                        .findAll()
                        .stream()
                        .map(InvoiceMapper::toResponse)
                        .toList();

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<InvoiceResponse> findById(

            @PathVariable
            @Positive(message = "O ID da fatura deve ser maior que zero.")
            Long id
    ) {

        Invoice invoice =
                invoiceService.findById(id);

        return ResponseEntity.ok(
                InvoiceMapper.toResponse(invoice)
        );
    }

}