package com.example.pw2_3_passe_escolar.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.time.LocalDate;

@Entity
@Table(name= "solicitacao_carteirinha")
@Data
public class SolicitacaoCarteirinha {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "O nome do estudante é obrigatório")
    @Column(name = "nome_estudante", nullable = false)
    private String nomeEstudante;

    @NotBlank(message = "A matrícula é obrigatória")
    @Column(name = "matricula", nullable = false)
    private String matricula;

    @NotBlank(message = "A linha de ônibus é obrigatória")
    @Column(name = "linha_onibus", nullable = false)
    private String linhaOnibus;

    @Column(name = "data_solicitacao", nullable = false)
    private LocalDate dataSolicitacao;

    @Column(name = "data_retirada_prevista")
    private LocalDate dataRetiradaPrevista;

    @Column(name = "status", nullable = false)
    private String status;
}
