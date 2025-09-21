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

    //http://localhost:8080/medicao/all
    @GetMapping("/all")
    public List<MedicaoEntity> findAll(){
        return medicaoService.findAll();
    }

    //http://localhost:8080/medicao
    //Adicionar ao body
    //{
    //        "patologista": {
    //            "idpatologista": 2
    //        },
    //        "laboratorio": {
    //            "idlaboratorio": 1
    //        },
    //        "largura": "4.4",
    //        "altura": "1.2"
    //    }
    @PostMapping
    public ResponseEntity<?> save(@RequestBody MedicaoEntity medicaoEntity){
        if(medicaoEntity.getIdmedicao() == null){
            medicaoService.save(medicaoEntity);
        }else{
            throw new RuntimeException("Id deve ser nulo para insercao");
        }
        return ResponseEntity.ok().build();
    }

    //http://localhost:8080/medicao
    //Adicionar ao body
    //{
    //    "idmedicao": 1,
    //        "patologista": {
    //            "idpatologista": 2
    //        },
    //        "laboratorio": {
    //            "idlaboratorio": 1
    //        },
    //        "largura": "4.5",
    //        "altura": "1.2"
    //    }
    @PutMapping
    public ResponseEntity<?> alterar(@RequestBody MedicaoEntity medicaoEntity){
        if (medicaoEntity.getIdmedicao() != null){
            medicaoService.save(medicaoEntity);
        }else{
            return ResponseEntity.status(400).body("Id nao deve ser nulo para a alteracao");
        }
        return ResponseEntity.ok().build();
    }

    //http://localhost:8080/medicao/{id}
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id){
        medicaoService.delete(id);
    }


    //http://localhost:8080/medicao/{id}
    @GetMapping("/{id}")
    public MedicaoEntity findById(@PathVariable Integer id){
        return medicaoService.findById(id);
    }
}
