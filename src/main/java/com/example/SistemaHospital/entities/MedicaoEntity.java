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
@Table(name = "medicoes")
public class MedicaoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column( name ="idmedicao")
    private Integer idmedicao;

    @JsonProperty("largura")
    @Column(name = "largura")
    private String largura;

    @JsonProperty("altura")
    @Column(name = "altura")
    private String altura;

    @OneToOne
    @JoinColumn(name = "idpatologista", nullable = false)
    @JsonIgnoreProperties({"laboratorio", "nome", "sobrenome", "matricula", ""})
    private PatologistaEntity patologista;

    @OneToOne
    @JoinColumn(name = "idlaboratorio", nullable = false)
    @JsonIgnoreProperties({"laboratorio", "endereco", "telefone", "cnpj", "nome"})
    private LaboratorioEntity laboratorio;
}
