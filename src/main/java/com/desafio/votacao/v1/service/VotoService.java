package com.desafio.votacao.v1.service;

import com.desafio.votacao.domain.dto.VotoRequest;
import com.desafio.votacao.domain.dto.VotoResponse;
import com.desafio.votacao.domain.model.SessaoVotacao;
import com.desafio.votacao.domain.model.Voto;
import com.desafio.votacao.domain.repository.SessaoVotacaoRepository;
import com.desafio.votacao.domain.repository.VotoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.OffsetDateTime;

@Service
public class VotoService {

    private final VotoRepository votoRepository;
    private final SessaoVotacaoRepository sessaoRepository;

    public VotoService(VotoRepository votoRepository,
                       SessaoVotacaoRepository sessaoRepository) {
        this.votoRepository = votoRepository;
        this.sessaoRepository = sessaoRepository;
    }

    @Transactional
    public VotoResponse votar(Long pautaId, VotoRequest request) {
        SessaoVotacao sessao = sessaoRepository.findByPautaId(pautaId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Nao existe sessao para esta pauta"));

        if (OffsetDateTime.now().isAfter(sessao.getFechaEm())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Sessao de votacao encerrada");
        }

        if (votoRepository.existsByPautaIdAndAssociadoId(pautaId, request.associadoId())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Associado ja votou nesta pauta");
        }

        Voto voto = new Voto();
        voto.setPauta(sessao.getPauta());
        voto.setAssociadoId(request.associadoId());
        voto.setOpcao(request.opcao());

        return VotoResponse.de(votoRepository.save(voto));
    }
}
