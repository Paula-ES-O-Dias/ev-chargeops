package com.evchargeops.backend.dto.invoiceitem;

import java.math.BigDecimal;

public record InvoiceItemResponse(

        Long id,

        String description,

        BigDecimal quantity,

        BigDecimal unitPrice,

        BigDecimal totalPrice,

        Long invoiceId,

        Long chargingSessionId

) {
}