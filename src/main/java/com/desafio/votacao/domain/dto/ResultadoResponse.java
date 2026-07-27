package com.desafio.votacao.domain.dto;

import com.desafio.votacao.domain.model.ResultadoVotacao;

public record ResultadoResponse(
        Long pautaId,
        long totalSim,
        long totalNao,
        long total,
        ResultadoVotacao resultado
) {
    public static ResultadoResponse de(Long pautaId, long totalSim, long totalNao) {
        long total = totalSim + totalNao;

        ResultadoVotacao resultado;
        if (totalSim > totalNao) {
            resultado = ResultadoVotacao.APROVADA;
        } else if (totalNao > totalSim) {
            resultado = ResultadoVotacao.REPROVADA;
        } else {
            resultado = ResultadoVotacao.EMPATE;
        }

        return new ResultadoResponse(pautaId, totalSim, totalNao, total, resultado);
    }
}
