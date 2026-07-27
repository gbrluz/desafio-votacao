package com.desafio.votacao.domain.dto;

import com.desafio.votacao.domain.model.SessaoVotacao;

import java.time.OffsetDateTime;

public record SessaoResponse(
        Long id,
        Long pautaId,
        OffsetDateTime abertaEm,
        OffsetDateTime fechaEm
) {
    public static SessaoResponse de(SessaoVotacao sessao) {
        return new SessaoResponse(
                sessao.getId(),
                sessao.getPauta().getId(),
                sessao.getAbertaEm(),
                sessao.getFechaEm()
        );
    }
}
