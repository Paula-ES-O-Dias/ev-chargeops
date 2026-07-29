package com.evchargeops.backend.dto.invoice;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.time.LocalDate;

public record CreateInvoiceRequest(

        @NotNull(message = "O mês de referência é obrigatório.")
        LocalDate referenceMonth,

        @NotNull(message = "A data de vencimento é obrigatória.")
        @Future(message = "A data de vencimento deve ser futura.")
        LocalDate dueDate,

        @NotNull(message = "O ID do usuário é obrigatório.")
        @Positive(message = "O ID do usuário deve ser maior que zero.")
        Long userId,

        @NotNull(message = "O ID da unidade é obrigatório.")
        @Positive(message = "O ID da unidade deve ser maior que zero.")
        Long unitId

) {
}