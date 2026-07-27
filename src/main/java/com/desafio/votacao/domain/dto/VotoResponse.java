package com.desafio.votacao.domain.dto;

import com.desafio.votacao.domain.model.OpcaoVoto;
import com.desafio.votacao.domain.model.Voto;

public record VotoResponse(
        Long id,
        Long pautaId,
        String associadoId,
        OpcaoVoto opcao
) {
    public static VotoResponse de(Voto voto) {
        return new VotoResponse(
                voto.getId(),
                voto.getPauta().getId(),
                voto.getAssociadoId(),
                voto.getOpcao()
        );
    }
}
