package com.desafio.votacao.domain.dto;

import jakarta.validation.constraints.Positive;

public record SessaoRequest(
        @Positive Integer duracaoEmMinutos
) {}
