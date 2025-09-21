package com.example.SistemaHospital.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PacienteDTO {
    private Integer idpaciente;
    private String nome;
    private String sobrenome;
    private String endereco;
    private String telefone;
}
