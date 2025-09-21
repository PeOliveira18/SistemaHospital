package com.example.SistemaHospital.entities;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Entity
@Table(name = "patologistas")
public class PatologistaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idpatologista")
    private Integer idpatologista;

    @JsonProperty("nome")
    @Column(name = "nome")
    private String nome;

    @JsonProperty("sobrenome")
    @Column(name = "sobrenome")
    private String sobrenome;

    @JsonProperty("matricula")
    @Column(name = "matricula")
    private String matricula;

    @OneToOne
    @JoinColumn(name = "idlaboratorio", nullable = false)
    @JsonIgnoreProperties({"nome", "endereco", "telefone", "cnpj"})
    private LaboratorioEntity laboratorio;

}
