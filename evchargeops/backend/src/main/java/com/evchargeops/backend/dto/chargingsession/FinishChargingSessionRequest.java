package com.evchargeops.backend.dto.chargingsession;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record FinishChargingSessionRequest(

        @NotNull(message = "A energia consumida é obrigatória.")
        @DecimalMin(
                value = "0.001",
                message = "A energia consumida deve ser maior que zero."
        )
        @Digits(
                integer = 10,
                fraction = 3,
                message = "A energia consumida deve ter no máximo 3 casas decimais."
        )
        BigDecimal energyConsumedKwh,

        @NotNull(message = "O preço por kWh é obrigatório.")
        @DecimalMin(
                value = "0.00",
                inclusive = true,
                message = "O preço por kWh não pode ser negativo."
        )
        @Digits(
                integer = 10,
                fraction = 4,
                message = "O preço por kWh deve ter no máximo 4 casas decimais."
        )
        BigDecimal pricePerKwh
) {
}