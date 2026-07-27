package com.desafio.votacao.domain.model;
import jakarta.persistence.*;

@Entity
public class Voto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    Pauta pauta;
    String associadoId;
    @Enumerated(EnumType.STRING)
    OpcaoVoto opcao;
}
