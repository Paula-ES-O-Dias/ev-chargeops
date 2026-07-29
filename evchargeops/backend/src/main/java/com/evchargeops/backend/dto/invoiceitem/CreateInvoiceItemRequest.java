package com.evchargeops.backend.dto.invoiceitem;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record CreateInvoiceItemRequest(

        @NotBlank(message = "A descrição é obrigatória.")
        String description,

        @NotNull(message = "A quantidade é obrigatória.")
        @DecimalMin(
                value = "0.001",
                message = "A quantidade deve ser maior que zero."
        )
        BigDecimal quantity,

        @NotNull(message = "O preço unitário é obrigatório.")
        @DecimalMin(
                value = "0.0001",
                message = "O preço unitário deve ser maior que zero."
        )
        BigDecimal unitPrice,

        @NotNull(message = "O ID da fatura é obrigatório.")
        @Positive(message = "O ID da fatura deve ser maior que zero.")
        Long invoiceId,

        @NotNull(message = "O ID da sessão é obrigatório.")
        @Positive(message = "O ID da sessão deve ser maior que zero.")
        Long chargingSessionId

) {
}