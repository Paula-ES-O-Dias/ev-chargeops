package com.evchargeops.backend.mapper;

import com.evchargeops.backend.dto.invoiceitem.InvoiceItemResponse;
import com.evchargeops.backend.model.InvoiceItem;

public class InvoiceItemMapper {

    private InvoiceItemMapper() {
    }

    public static InvoiceItemResponse toResponse(
            InvoiceItem invoiceItem
    ) {

        return new InvoiceItemResponse(

                invoiceItem.getId(),

                invoiceItem.getDescription(),

                invoiceItem.getQuantity(),

                invoiceItem.getUnitPrice(),

                invoiceItem.getTotalPrice(),

                invoiceItem.getInvoice().getId(),

                invoiceItem.getChargingSession().getId()

        );
    }

}