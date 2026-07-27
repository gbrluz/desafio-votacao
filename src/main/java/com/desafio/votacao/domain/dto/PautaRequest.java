package com.desafio.votacao.domain.dto;

import jakarta.validation.constraints.NotBlank;

public record PautaRequest(
        @NotBlank String titulo,
        String descricao
) {}
