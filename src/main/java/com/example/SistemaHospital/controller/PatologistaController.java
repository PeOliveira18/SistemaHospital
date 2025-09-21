package com.example.SistemaHospital.controller;


import com.example.SistemaHospital.entities.PacienteEntity;
import com.example.SistemaHospital.entities.PatologistaEntity;
import com.example.SistemaHospital.services.PacienteService;
import com.example.SistemaHospital.services.PatologistaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/patologistas")
public class PatologistaController {

    @Autowired
    private PatologistaService patologistaService;

    @GetMapping("/all")
    public List<PatologistaEntity> findAll(){
        return patologistaService.findAll();
    }

    @PostMapping
    public ResponseEntity<?> save(@RequestBody PatologistaEntity patologistaEntity){
        if(patologistaEntity.getIdpatologista() == null){
            patologistaService.save(patologistaEntity);
        }else{
            throw new RuntimeException("Id deve ser nulo para insercao");
        }
        return ResponseEntity.ok().build();
    }

    @PutMapping
    public ResponseEntity<?> alterar(@RequestBody PatologistaEntity patologistaEntity){
        if (patologistaEntity.getIdpatologista() != null){
            patologistaService.save(patologistaEntity);
        }else{
            return ResponseEntity.status(400).body("Id nao deve ser nulo para a alteracao");
        }
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id){
        patologistaService.delete(id);
    }

    @GetMapping("/{id}")
    public PatologistaEntity findById(@PathVariable Integer id){
        return patologistaService.findById(id);
    }
}
