package com.example.SistemaHospital.services;

import com.example.SistemaHospital.entities.PacienteEntity;
import com.example.SistemaHospital.entities.PatologistaEntity;
import com.example.SistemaHospital.repository.PacienteRepository;
import com.example.SistemaHospital.repository.PatologistaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatologistaService {

    @Autowired
    private PatologistaRepository patologistaRepository;

    public List<PatologistaEntity> findAll() {
        return patologistaRepository.findAll();
    }

    public void save(PatologistaEntity patologista){
        patologistaRepository.save(patologista);
    }

    public void delete(Integer id){
        patologistaRepository.deleteById(id);
    }

    public PatologistaEntity findById(Integer id){
        return patologistaRepository.findById(id).orElse(null);
    }
}
