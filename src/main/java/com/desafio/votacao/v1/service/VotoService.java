package com.desafio.votacao.v1.service;

import com.desafio.votacao.domain.dto.VotoRequest;
import com.desafio.votacao.domain.dto.VotoResponse;
import com.desafio.votacao.domain.exception.ConflitoException;
import com.desafio.votacao.domain.exception.RecursoNaoEncontradoException;
import com.desafio.votacao.domain.model.SessaoVotacao;
import com.desafio.votacao.domain.model.Voto;
import com.desafio.votacao.domain.repository.SessaoVotacaoRepository;
import com.desafio.votacao.domain.repository.VotoRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;

@Slf4j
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
                .orElseThrow(() -> new RecursoNaoEncontradoException("Nao existe sessao para esta pauta"));

        if (OffsetDateTime.now().isAfter(sessao.getFechaEm())) {
            throw new ConflitoException("Sessao de votacao encerrada");
        }

        if (votoRepository.existsByPautaIdAndAssociadoId(pautaId, request.associadoId())) {
            throw new ConflitoException("Associado ja votou nesta pauta");
        }

        Voto voto = new Voto();
        voto.setPauta(sessao.getPauta());
        voto.setAssociadoId(request.associadoId());
        voto.setOpcao(request.opcao());

        Voto salvo = votoRepository.save(voto);
        log.info("Voto registrado: pautaId={}, associadoId={}, opcao={}", pautaId, salvo.getAssociadoId(), salvo.getOpcao());
        return VotoResponse.de(salvo);
    }
}
