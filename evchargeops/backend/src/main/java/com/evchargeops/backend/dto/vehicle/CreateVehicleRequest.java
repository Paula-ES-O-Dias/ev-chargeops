package com.evchargeops.backend.dto.vehicle;

import com.evchargeops.backend.model.enums.ConnectorType;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record CreateVehicleRequest(

        @NotBlank(message = "A placa é obrigatória.")
        @Size(
                min = 7,
                max = 10,
                message = "A placa deve possuir entre 7 e 10 caracteres."
        )
        String licensePlate,

        @NotBlank(message = "O fabricante é obrigatório.")
        @Size(
                max = 100,
                message = "O fabricante deve possuir no máximo 100 caracteres."
        )
        String manufacturer,

        @NotBlank(message = "O modelo é obrigatório.")
        @Size(
                max = 100,
                message = "O modelo deve possuir no máximo 100 caracteres."
        )
        String model,

        @NotNull(message = "A capacidade da bateria é obrigatória.")
        @Positive(message = "A capacidade da bateria deve ser maior que zero.")
        BigDecimal batteryCapacityKwh,

        @NotNull(message = "O tipo de conector é obrigatório.")
        ConnectorType connectorType,

        @NotNull(message = "O proprietário é obrigatório.")
        @Positive(message = "O ID do proprietário deve ser maior que zero.")
        Long ownerId

) {
}