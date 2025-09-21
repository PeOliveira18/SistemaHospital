package com.example.SistemaHospital.controller;

import com.example.SistemaHospital.entities.DiagnosticoEntity;
import com.example.SistemaHospital.entities.PacienteEntity;
import com.example.SistemaHospital.services.DiagnosticoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/diagnosticos")
public class DiagnosticoController {

    @Autowired
    private DiagnosticoService diagnosticoService;

    @GetMapping("/all")
    public List<DiagnosticoEntity> findAll(){
        return diagnosticoService.findAll();
    }

    @PostMapping
    public ResponseEntity<?> save(@RequestBody DiagnosticoEntity diagnosticoEntity){
        if(diagnosticoEntity.getIddiagnostico() == null){
            diagnosticoService.save(diagnosticoEntity);
        }else{
            throw new RuntimeException("Id deve ser nulo para insercao");
        }
        return ResponseEntity.ok().build();
    }

    @PutMapping
    public ResponseEntity<?> alterar(@RequestBody DiagnosticoEntity diagnosticoEntity){
        if (diagnosticoEntity.getIddiagnostico() != null){
            diagnosticoService.save(diagnosticoEntity);
        }else{
            return ResponseEntity.status(400).body("Id nao deve ser nulo para a alteracao");
        }
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id){
        diagnosticoService.delete(id);
    }

    @GetMapping("/{id}")
    public DiagnosticoEntity findById(@PathVariable Integer id){
        return diagnosticoService.findById(id);
    }

}
