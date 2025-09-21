package com.example.SistemaHospital.controller;


import com.example.SistemaHospital.entities.PacienteEntity;
import com.example.SistemaHospital.services.PacienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pacientes")
public class PacienteController {

    @Autowired
    private PacienteService pacienteService;


    //http://localhost:8080/pacientes/all
    @GetMapping("/all")
    public List<PacienteEntity> findAll(){
        return pacienteService.findAll();
    }


    //http://localhost:8080/pacientes
    //Adicionar ao body
    //{
    //    "diagnostico": {
    //        "iddiagnostico": 1
    //    },
    //    "nome": "diego",
    //    "cpf" : "69854521250",
    //    "email": "emailteste22@gmail.com",
    //    "endereco": "rua teste xy",
    //    "telefone": "887564232",
    //    "sobrenome": "Silva"
    //}
    @PostMapping
    public ResponseEntity<?> save(@RequestBody PacienteEntity pacienteEntity){
        if(pacienteEntity.getIdpaciente() == null){
            pacienteService.save(pacienteEntity);
        }else{
            throw new RuntimeException("Id deve ser nulo para insercao");
        }
        return ResponseEntity.ok().build();
    }

    //http://localhost:8080/pacientes
    //Adicionar ao body
    //{
    //    "idpaciente": 2,
    //    "diagnostico": {
    //        "iddiagnostico": 1
    //    },
    //    "nome": "diego",
    //    "cpf" : "69854521250",
    //    "email": "emailteste22@gmail.com",
    //    "endereco": "rua teste xy",
    //    "telefone": "887564232",
    //    "sobrenome": "amaral"
    //}
    @PutMapping
    public ResponseEntity<?> alterar(@RequestBody PacienteEntity pacienteEntity){
        if (pacienteEntity.getIdpaciente() != null){
            pacienteService.save(pacienteEntity);
        }else{
            return ResponseEntity.status(400).body("Id nao deve ser nulo para a alteracao");
        }
        return ResponseEntity.ok().build();
    }

    //http://localhost:8080/pacientes/{id}
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id){
        pacienteService.delete(id);
    }


    //http://localhost:8080/pacientes/{id}
    @GetMapping("/{id}")
    public PacienteEntity findById(@PathVariable Integer id){
        return pacienteService.findById(id);
    }

}
