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

    //http://localhost:8080/diagnosticos/all
    @GetMapping("/all")
    public List<DiagnosticoEntity> findAll(){
        return diagnosticoService.findAll();
    }


    //http://localhost:8080/diagnosticos
    //Adicionar ao body
    //{
    //    "descricao": "Tecido com chance alta de cancer",
    //    "data": "25-07-25",
    //    "medicao": {
    //        "idmedicao": 1
    //    }
    //}
    @PostMapping
    public ResponseEntity<?> save(@RequestBody DiagnosticoEntity diagnosticoEntity){
        if(diagnosticoEntity.getIddiagnostico() == null){
            diagnosticoService.save(diagnosticoEntity);
        }else{
            throw new RuntimeException("Id deve ser nulo para insercao");
        }
        return ResponseEntity.ok().build();
    }


    //http://localhost:8080/diagnosticos
    //Adicionar ao body
    //{
    //    "iddiagnostico" : 3,
    //    "descricao": "Tecido com chance alta de cancer",
    //    "data": "25-06-25",
    //    "medicao": {
    //        "idmedicao": 1
    //    }
    //}
    @PutMapping
    public ResponseEntity<?> alterar(@RequestBody DiagnosticoEntity diagnosticoEntity){
        if (diagnosticoEntity.getIddiagnostico() != null){
            diagnosticoService.save(diagnosticoEntity);
        }else{
            return ResponseEntity.status(400).body("Id nao deve ser nulo para a alteracao");
        }
        return ResponseEntity.ok().build();
    }

    //http://localhost:8080/diagnosticos
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id){
        diagnosticoService.delete(id);
    }


    //http://localhost:8080/diagnosticos/{id}
    @GetMapping("/{id}")
    public DiagnosticoEntity findById(@PathVariable Integer id){
        return diagnosticoService.findById(id);
    }

}
