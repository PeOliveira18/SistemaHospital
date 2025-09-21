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

    @GetMapping("/all")
    public List<PacienteEntity> findAll(){
        return pacienteService.findAll();
    }

    @PostMapping
    public ResponseEntity<?> save(@RequestBody PacienteEntity pacienteEntity){
        if(pacienteEntity.getIdpaciente() == null){
            pacienteService.save(pacienteEntity);
        }else{
            throw new RuntimeException("Id deve ser nulo para insercao");
        }
        return ResponseEntity.ok().build();
    }

    @PutMapping
    public ResponseEntity<?> alterar(@RequestBody PacienteEntity pacienteEntity){
        if (pacienteEntity.getIdpaciente() != null){
            pacienteService.save(pacienteEntity);
        }else{
            return ResponseEntity.status(400).body("Id nao deve ser nulo para a alteracao");
        }
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id){
        pacienteService.delete(id);
    }

    @GetMapping("/{id}")
    public PacienteEntity findById(@PathVariable Integer id){
        return pacienteService.findById(id);
    }

}
