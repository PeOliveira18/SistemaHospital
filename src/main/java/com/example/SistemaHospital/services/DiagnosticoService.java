package com.example.SistemaHospital.services;

import com.example.SistemaHospital.entities.DiagnosticoEntity;
import com.example.SistemaHospital.entities.PacienteEntity;
import com.example.SistemaHospital.repository.DiagnosticoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DiagnosticoService {

    @Autowired
    private DiagnosticoRepository diagnosticoRepository;

    public List<DiagnosticoEntity> findAll() {
        return diagnosticoRepository.findAll();
    }

    public void save(DiagnosticoEntity diagnosticoEntity){
        diagnosticoRepository.save(diagnosticoEntity);
    }

    public void delete(Integer id){
        diagnosticoRepository.deleteById(id);
    }

    public DiagnosticoEntity findById(Integer id){
        return diagnosticoRepository.findById(id).orElse(null);
    }
}
