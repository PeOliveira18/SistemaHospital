package com.example.SistemaHospital.services;


import com.example.SistemaHospital.entities.LaboratorioEntity;
import com.example.SistemaHospital.entities.PacienteEntity;
import com.example.SistemaHospital.repository.LaboratorioRepository;
import com.example.SistemaHospital.repository.PacienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LaboratorioService {

    @Autowired
    private LaboratorioRepository laboratorioRepository;

    public List<LaboratorioEntity> findAll() {
        return laboratorioRepository.findAll();
    }

    public void save(LaboratorioEntity laboratorioEntity){
        laboratorioRepository.save(laboratorioEntity);
    }

    public void delete(Integer id){
        laboratorioRepository.deleteById(id);
    }

    public LaboratorioEntity findById(Integer id){
        return laboratorioRepository.findById(id).orElse(null);
    }

}
