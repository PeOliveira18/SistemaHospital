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


    //http://localhost:8080/patologistas/all
    @GetMapping("/all")
    public List<PatologistaEntity> findAll(){
        return patologistaService.findAll();
    }


    //http://localhost:8080/patologistas
    //Adicionar ao body
    //{
    //        "laboratorio": {
    //            "idlaboratorio": 1
    //        },
    //        "nome": "Clieton",
    //        "sobrenome": "silva",
    //        "matricula": "5564"
    //   }
    @PostMapping
    public ResponseEntity<?> save(@RequestBody PatologistaEntity patologistaEntity){
        if(patologistaEntity.getIdpatologista() == null){
            patologistaService.save(patologistaEntity);
        }else{
            throw new RuntimeException("Id deve ser nulo para insercao");
        }
        return ResponseEntity.ok().build();
    }


    //http://localhost:8080/patologistas
    //Adicionar ao body
    //{
    //    "idpatologista": 2,
    //        "laboratorio": {
    //            "idlaboratorio": 1
    //        },
    //        "nome": "Clietom",
    //        "sobrenome": "silva",
    //        "matricula": "5564"
    //    }
    @PutMapping
    public ResponseEntity<?> alterar(@RequestBody PatologistaEntity patologistaEntity){
        if (patologistaEntity.getIdpatologista() != null){
            patologistaService.save(patologistaEntity);
        }else{
            return ResponseEntity.status(400).body("Id nao deve ser nulo para a alteracao");
        }
        return ResponseEntity.ok().build();
    }

    //http://localhost:8080/patologistas/{id}
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id){
        patologistaService.delete(id);
    }

    //http://localhost:8080/patologistas/{id}
    @GetMapping("/{id}")
    public PatologistaEntity findById(@PathVariable Integer id){
        return patologistaService.findById(id);
    }
}
