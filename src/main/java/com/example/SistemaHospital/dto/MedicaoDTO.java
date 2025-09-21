package com.example.SistemaHospital.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MedicaoDTO {
    private Integer idmedicao;
    private Integer idpatologista;
    private Integer idlaboratorio;
    private String largura;
    private String altura;

}
