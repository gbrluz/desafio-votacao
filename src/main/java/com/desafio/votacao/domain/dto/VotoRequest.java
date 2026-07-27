package com.desafio.votacao.domain.dto;

import com.desafio.votacao.domain.model.OpcaoVoto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record VotoRequest(
        @NotBlank String associadoId,
        @NotNull OpcaoVoto opcao
) {}
