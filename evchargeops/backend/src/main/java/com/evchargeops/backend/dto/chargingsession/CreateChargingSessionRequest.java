package com.evchargeops.backend.dto.chargingsession;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record CreateChargingSessionRequest(

        @NotNull(message = "O ID do usuário é obrigatório.")
        @Positive(message = "O ID do usuário deve ser maior que zero.")
        Long userId,

        @NotNull(message = "O ID do veículo é obrigatório.")
        @Positive(message = "O ID do veículo deve ser maior que zero.")
        Long vehicleId,

        @NotNull(message = "O ID do carregador é obrigatório.")
        @Positive(message = "O ID do carregador deve ser maior que zero.")
        Long chargerId
) {
}