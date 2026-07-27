package com.desafio.votacao.v1.controller;

import com.desafio.votacao.domain.dto.ResultadoResponse;
import com.desafio.votacao.v1.service.ResultadoService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/pautas/{pautaId}/resultado")
public class ResultadoController {

    private final ResultadoService service;

    public ResultadoController(ResultadoService service) {
        this.service = service;
    }

    @GetMapping
    public ResultadoResponse resultado(@PathVariable Long pautaId) {
        return service.apurar(pautaId);
    }
}
