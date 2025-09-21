package com.example.SistemaHospital.controller;


import com.example.SistemaHospital.entities.LaboratorioEntity;
import com.example.SistemaHospital.entities.PacienteEntity;
import com.example.SistemaHospital.services.LaboratorioService;
import com.example.SistemaHospital.services.PacienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/laboratorios")
public class LaboratorioController {

    @Autowired
    private LaboratorioService laboratorioService;


    //http://localhost:8080/laboratorios/all
    @GetMapping("/all")
    public List<LaboratorioEntity> findAll(){
        return laboratorioService.findAll();
    }


    //http://localhost:8080/laboratorios
    //Adicionar ao body
    //{
    //        "nome": "Dasa",
    //        "endereco": "Rua nao principal 775",
    //        "telefone": "1198171733",
    //        "cnpj": "12.4445..55.556"
    //}
    @PostMapping
    public ResponseEntity<?> save(@RequestBody LaboratorioEntity laboratorioEntity){
        if(laboratorioEntity.getIdlaboratorio() == null){
            laboratorioService.save(laboratorioEntity);
        }else{
            throw new RuntimeException("Id deve ser nulo para insercao");
        }
        return ResponseEntity.ok().build();
    }

    //http://localhost:8080/laboratorios
    //Adicionar ao body
    //{
    //        "idlaboratorio": 3,
    //        "nome": "Dasa",
    //        "endereco": "Rua nao principal 775",
    //        "telefone": "1198171733",
    //        "cnpj": "12.4445..55.556"
    //}
    @PutMapping
    public ResponseEntity<?> alterar(@RequestBody LaboratorioEntity laboratorioEntity){
        if (laboratorioEntity.getIdlaboratorio() != null){
            laboratorioService.save(laboratorioEntity);
        }else{
            return ResponseEntity.status(400).body("Id nao deve ser nulo para a alteracao");
        }
        return ResponseEntity.ok().build();
    }

    //http://localhost:8080/laboratorios/{id}
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id){
        laboratorioService.delete(id);
    }


    //http://localhost:8080/laboratorios/{id}
    @GetMapping("/{id}")
    public LaboratorioEntity findById(@PathVariable Integer id){
        return laboratorioService.findById(id);
    }
}


