package com.desafio.votacao.domain.dto;

import com.desafio.votacao.domain.model.Pauta;

import java.time.OffsetDateTime;

public record PautaResponse(
        Long id,
        String titulo,
        String descricao,
        OffsetDateTime criadaEm
) {
    public static PautaResponse de(Pauta pauta) {
        return new PautaResponse(
                pauta.getId(), pauta.getTitulo(), pauta.getDescricao(),
                pauta.getCriadaEm()
        );
    }
}
