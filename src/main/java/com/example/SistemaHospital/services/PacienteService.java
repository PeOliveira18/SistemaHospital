package com.example.SistemaHospital.services;


import com.example.SistemaHospital.entities.PacienteEntity;
import com.example.SistemaHospital.repository.PacienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PacienteService {

    @Autowired
    private PacienteRepository pacienteRepository;

    public List<PacienteEntity> findAll() {
        return pacienteRepository.findAll();
    }

    public void save(PacienteEntity usuario){
        pacienteRepository.save(usuario);
    }

    public void delete(Integer id){
        pacienteRepository.deleteById(id);
    }

    public PacienteEntity findById(Integer id){
        return pacienteRepository.findById(id).orElse(null);
    }

}
