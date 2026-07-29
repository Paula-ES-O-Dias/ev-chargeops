package com.evchargeops.backend.dto.charger;

import com.evchargeops.backend.model.ChargerStatus;
import com.evchargeops.backend.model.enums.ConnectorType;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record CreateChargerRequest(

        @NotBlank(message = "O código do carregador é obrigatório.")
        @Size(
                max = 50,
                message = "O código deve possuir no máximo 50 caracteres."
        )
        String code,

        @NotBlank(message = "O nome do carregador é obrigatório.")
        @Size(
                max = 100,
                message = "O nome deve possuir no máximo 100 caracteres."
        )
        String name,

        @NotNull(message = "A potência máxima é obrigatória.")
        @Positive(message = "A potência máxima deve ser maior que zero.")
        BigDecimal maximumPowerKw,

        @NotNull(message = "O tipo de conector é obrigatório.")
        ConnectorType connectorType,

        @NotNull(message = "O status do carregador é obrigatório.")
        ChargerStatus status,

        @NotNull(message = "A unidade é obrigatória.")
        @Positive(message = "O ID da unidade deve ser maior que zero.")
        Long unitId

) {
}