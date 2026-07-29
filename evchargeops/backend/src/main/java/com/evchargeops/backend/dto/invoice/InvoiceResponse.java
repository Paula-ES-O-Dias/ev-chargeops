package com.evchargeops.backend.dto.invoice;

import com.evchargeops.backend.model.InvoiceStatus;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.OffsetDateTime;

public record InvoiceResponse(

        Long id,

        LocalDate referenceMonth,

        OffsetDateTime issuedAt,

        LocalDate dueDate,

        BigDecimal totalAmount,

        InvoiceStatus status,

        Long userId,

        String userName,

        Long unitId,

        String unitName

) {
}