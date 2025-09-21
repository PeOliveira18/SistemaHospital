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
@Table(name = "patologistas")
public class PatologistaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idpatologista")
    private Integer idpatologista;

    @JsonProperty("nome")
    @Column(name = "nome")
    private String nome;

    @OneToOne
    @JoinColumn(name = "idlaboratorio", nullable = false)
    private LaboratorioEntity laboratorio;

}
