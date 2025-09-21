package com.example.SistemaHospital.controller;


import com.example.SistemaHospital.entities.MedicaoEntity;
import com.example.SistemaHospital.entities.PacienteEntity;
import com.example.SistemaHospital.services.MedicaoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/medicao")
public class MedicaoController {

    @Autowired
    private MedicaoService medicaoService;

    @GetMapping("/all")
    public List<MedicaoEntity> findAll(){
        return medicaoService.findAll();
    }

    @PostMapping
    public ResponseEntity<?> save(@RequestBody MedicaoEntity medicaoEntity){
        if(medicaoEntity.getIdmedicao() == null){
            medicaoService.save(medicaoEntity);
        }else{
            throw new RuntimeException("Id deve ser nulo para insercao");
        }
        return ResponseEntity.ok().build();
    }

    @PutMapping
    public ResponseEntity<?> alterar(@RequestBody MedicaoEntity medicaoEntity){
        if (medicaoEntity.getIdmedicao() != null){
            medicaoService.save(medicaoEntity);
        }else{
            return ResponseEntity.status(400).body("Id nao deve ser nulo para a alteracao");
        }
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id){
        medicaoService.delete(id);
    }

    @GetMapping("/{id}")
    public MedicaoEntity findById(@PathVariable Integer id){
        return medicaoService.findById(id);
    }
}
