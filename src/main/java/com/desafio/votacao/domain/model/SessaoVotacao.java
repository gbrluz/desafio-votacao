package com.desafio.votacao.domain.model;

import jakarta.persistence.*;

import java.time.OffsetDateTime;
import java.util.Date;

@Entity
public class SessaoVotacao {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    @ManyToOne (fetch = FetchType.LAZY)
    Pauta pauta;
    OffsetDateTime abertaEm;
    OffsetDateTime fechaEm;
}
