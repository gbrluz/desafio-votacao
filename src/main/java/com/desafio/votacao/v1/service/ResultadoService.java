package com.desafio.votacao.v1.service;

import com.desafio.votacao.domain.dto.ResultadoResponse;
import com.desafio.votacao.domain.exception.RecursoNaoEncontradoException;
import com.desafio.votacao.domain.model.OpcaoVoto;
import com.desafio.votacao.domain.repository.PautaRepository;
import com.desafio.votacao.domain.repository.VotoRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class ResultadoService {

    private final VotoRepository votoRepository;
    private final PautaRepository pautaRepository;

    public ResultadoService(VotoRepository votoRepository,
                            PautaRepository pautaRepository) {
        this.votoRepository = votoRepository;
        this.pautaRepository = pautaRepository;
    }

    public ResultadoResponse apurar(Long pautaId) {
        if (!pautaRepository.existsById(pautaId)) {
            throw new RecursoNaoEncontradoException("Pauta nao encontrada");
        }

        long totalSim = votoRepository.countByPautaIdAndOpcao(pautaId, OpcaoVoto.SIM);
        long totalNao = votoRepository.countByPautaIdAndOpcao(pautaId, OpcaoVoto.NAO);

        log.info("Resultado apurado: pautaId={}, sim={}, nao={}", pautaId, totalSim, totalNao);
        return ResultadoResponse.de(pautaId, totalSim, totalNao);
    }
}
