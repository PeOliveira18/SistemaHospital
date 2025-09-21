package com.example.SistemaHospital.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DiagnosticoDTO {
    private Integer iddiagnostico;
    private Integer idmedicao;
    private String descricao;
    private String data;
}
