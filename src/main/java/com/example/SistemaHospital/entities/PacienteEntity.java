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
@Table(name = "pacientes")
public class PacienteEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column( name = "idpaciente")
    private Integer idpaciente;

    @JsonProperty("nome")
    @Column(name = "nome")
    private String nome;

    @JsonProperty("cpf")
    @Column(name = "cpf")
    private String cpf;

    @JsonProperty("email")
    @Column(name = "email")
    private String email;

    @JsonProperty("sobrenome")
    @Column(name = "sobrenome")
    private String sobrenome;

    @JsonProperty("endereco")
    @Column(name = "endereco")
    private String endereco;

    @JsonProperty("telefone")
    @Column(name = "telefone")
    private String telefone;

    @OneToOne
    @JoinColumn(name = "iddiagnostico", nullable = false)
    @JsonIgnoreProperties({"medicao", "descricao", "data"})
    private DiagnosticoEntity diagnostico;
}
