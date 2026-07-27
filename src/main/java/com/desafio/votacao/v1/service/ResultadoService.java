package com.desafio.votacao.v1.service;

import com.desafio.votacao.domain.dto.ResultadoResponse;
import com.desafio.votacao.domain.model.OpcaoVoto;
import com.desafio.votacao.domain.repository.PautaRepository;
import com.desafio.votacao.domain.repository.VotoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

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
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Pauta nao encontrada");
        }

        long totalSim = votoRepository.countByPautaIdAndOpcao(pautaId, OpcaoVoto.SIM);
        long totalNao = votoRepository.countByPautaIdAndOpcao(pautaId, OpcaoVoto.NAO);

        return ResultadoResponse.de(pautaId, totalSim, totalNao);
    }
}
