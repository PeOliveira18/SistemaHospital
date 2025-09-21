package com.example.SistemaHospital.entities;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Entity
@Table(name = "laboratorio")
public class LaboratorioEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idlaboratorio")
    private Integer idlaboratorio;

    @JsonProperty("nome")
    @Column(name = "nome")
    private String nome;

    @JsonProperty("endereco")
    @Column(name = "endereco")
    private String endereco;

    @JsonProperty("telefone")
    @Column(name = "telefone")
    private String telefone;

    @JsonProperty("cnpj")
    @Column(name = "cnpj")
    private String cnpj;

}
