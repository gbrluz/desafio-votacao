package com.desafio.votacao.v1.service;

import com.desafio.votacao.domain.dto.SessaoRequest;
import com.desafio.votacao.domain.dto.SessaoResponse;
import com.desafio.votacao.domain.model.Pauta;
import com.desafio.votacao.domain.model.SessaoVotacao;
import com.desafio.votacao.domain.repository.PautaRepository;
import com.desafio.votacao.domain.repository.SessaoVotacaoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.OffsetDateTime;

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
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Pauta nao encontrada"));

        if (sessaoRepository.existsByPautaId(pautaId)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Ja existe sessao para esta pauta");
        }

        int minutos = (request != null && request.duracaoEmMinutos() != null)
                ? request.duracaoEmMinutos()
                : DURACAO_PADRAO_MINUTOS;

        OffsetDateTime agora = OffsetDateTime.now();
        SessaoVotacao sessao = new SessaoVotacao();
        sessao.setPauta(pauta);
        sessao.setAbertaEm(agora);
        sessao.setFechaEm(agora.plusMinutes(minutos));

        return SessaoResponse.de(sessaoRepository.save(sessao));
    }
}
