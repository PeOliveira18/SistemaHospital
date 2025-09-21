package com.example.SistemaHospital.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LaboratorioDTO {
    private Integer idlaboratorio;
    private String nome;
    private String endereco;
    private String telefone;
    private String cnpj;
}
