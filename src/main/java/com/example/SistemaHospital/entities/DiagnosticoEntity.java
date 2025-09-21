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
@Table(name = "diagnosticos")
public class DiagnosticoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column( name ="iddiagnostico")
    private Integer iddiagnostico;

    @JsonProperty("descricao")
    @Column(name = "descricao")
    private String descricao;

    @JsonProperty("data")
    @Column(name = "data")
    private String data;

    @OneToOne
    @JoinColumn(name = "idmedicao", nullable = false)
    @JsonIgnoreProperties({"patologista", "laboratorio", "largura", "altura"})
    private MedicaoEntity medicao;
}
