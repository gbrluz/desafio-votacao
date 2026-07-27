package com.desafio.votacao.v1.service;

import com.desafio.votacao.domain.dto.PautaRequest;
import com.desafio.votacao.domain.dto.PautaResponse;
import com.desafio.votacao.domain.model.Pauta;
import com.desafio.votacao.domain.repository.PautaRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class PautaService {

    private final PautaRepository repository;

    public PautaService(PautaRepository repository) {
        this.repository = repository;
    }

    public PautaResponse criar(PautaRequest request) {
        Pauta pauta = new Pauta();
        pauta.setTitulo(request.titulo());
        pauta.setDescricao(request.descricao());
        Pauta salva = repository.save(pauta);
        log.info("Pauta criada: id={}, titulo={}", salva.getId(), salva.getTitulo());
        return PautaResponse.de(salva);
    }
}
