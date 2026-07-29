package com.evchargeops.backend.dto.unit;

import com.evchargeops.backend.model.enums.State;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CreateUnitRequest(

        @NotBlank(message = "O nome da unidade é obrigatório.")
        @Size(
                max = 150,
                message = "O nome da unidade deve possuir no máximo 150 caracteres."
        )
        String name,

        @Size(
                max = 500,
                message = "A descrição deve possuir no máximo 500 caracteres."
        )
        String description,

        @NotBlank(message = "A cidade é obrigatória.")
        @Size(
                max = 100,
                message = "A cidade deve possuir no máximo 100 caracteres."
        )
        String city,

        @NotNull(message = "O estado é obrigatório.")
        State state

) {
}