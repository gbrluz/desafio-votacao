package com.desafio.votacao.v1.service;

import com.desafio.votacao.domain.dto.SessaoRequest;
import com.desafio.votacao.domain.dto.SessaoResponse;
import com.desafio.votacao.domain.exception.ConflitoException;
import com.desafio.votacao.domain.exception.RecursoNaoEncontradoException;
import com.desafio.votacao.domain.model.Pauta;
import com.desafio.votacao.domain.model.SessaoVotacao;
import com.desafio.votacao.domain.repository.PautaRepository;
import com.desafio.votacao.domain.repository.SessaoVotacaoRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;

@Slf4j
@Service
public class SessaoVotacaoService {

    private static final int DURACAO_PADRAO_MINUTOS = 1;

    private final SessaoVotacaoRepository sessaoRepository;
    private final PautaRepository pautaRepository;

    public SessaoVotacaoService(SessaoVotacaoRepository sessaoRepository,
                                PautaRepository pautaRepository) {
        this.sessaoRepository = sessaoRepository;
        this.pautaRepository = pautaRepository;
    }

    public SessaoResponse abrir(Long pautaId, SessaoRequest request) {
        Pauta pauta = pautaRepository.findById(pautaId)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Pauta nao encontrada"));

        if (sessaoRepository.existsByPautaId(pautaId)) {
            throw new ConflitoException("Ja existe sessao para esta pauta");
        }

        int minutos = (request != null && request.duracaoEmMinutos() != null)
                ? request.duracaoEmMinutos()
                : DURACAO_PADRAO_MINUTOS;

        OffsetDateTime agora = OffsetDateTime.now();
        SessaoVotacao sessao = new SessaoVotacao();
        sessao.setPauta(pauta);
        sessao.setAbertaEm(agora);
        sessao.setFechaEm(agora.plusMinutes(minutos));

        SessaoVotacao salva = sessaoRepository.save(sessao);
        log.info("Sessao aberta: pautaId={}, duracaoMin={}, fechaEm={}", pautaId, minutos, salva.getFechaEm());
        return SessaoResponse.de(salva);
    }
}
