package com.evchargeops.backend.mapper;

import com.evchargeops.backend.dto.invoice.InvoiceResponse;
import com.evchargeops.backend.model.Invoice;

public class InvoiceMapper {

    private InvoiceMapper() {
    }

    public static InvoiceResponse toResponse(
            Invoice invoice
    ) {

        return new InvoiceResponse(

                invoice.getId(),

                invoice.getReferenceMonth(),

                invoice.getIssuedAt(),

                invoice.getDueDate(),

                invoice.getTotalAmount(),

                invoice.getStatus(),

                invoice.getUser().getId(),

                invoice.getUser().getName(),

                invoice.getUnit().getId(),

                invoice.getUnit().getName()

        );
    }
}