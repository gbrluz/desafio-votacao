package com.desafio.votacao.domain.repository;

import com.desafio.votacao.domain.model.OpcaoVoto;
import com.desafio.votacao.domain.model.Voto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VotoRepository extends JpaRepository<Voto, Long> {
    boolean existsByPautaIdAndAssociadoId(Long pautaId, String associadoId);

    long countByPautaIdAndOpcao(Long pautaId, OpcaoVoto opcao);
}
