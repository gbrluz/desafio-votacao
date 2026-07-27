package com.desafio.votacao.v1.service;

import com.desafio.votacao.domain.dto.PautaRequest;
import com.desafio.votacao.domain.dto.PautaResponse;
import com.desafio.votacao.domain.model.Pauta;
import com.desafio.votacao.domain.repository.PautaRepository;
import org.springframework.stereotype.Service;

@Service
public class PautaService {

    private final PautaRepository repository;

    public PautaService(PautaRepository repository){
        this.repository = repository;
    }
    public PautaResponse criar(PautaRequest request){
        Pauta pauta = new Pauta();
        pauta.setTitulo(request.titulo());
        pauta.setDescricao(request.descricao());
        return PautaResponse.de(repository.save(pauta));
    }
}
