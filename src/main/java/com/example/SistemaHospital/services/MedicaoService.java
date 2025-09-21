package com.example.SistemaHospital.services;

import com.example.SistemaHospital.entities.MedicaoEntity;
import com.example.SistemaHospital.entities.PacienteEntity;
import com.example.SistemaHospital.repository.MedicaoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MedicaoService {

    @Autowired
    private MedicaoRepository medicaoRepository;

    public List<MedicaoEntity> findAll() {
        return medicaoRepository.findAll();
    }

    public void save(MedicaoEntity medicaoEntity){
        medicaoRepository.save(medicaoEntity);
    }

    public void delete(Integer id){
        medicaoRepository.deleteById(id);
    }

    public MedicaoEntity findById(Integer id){
        return medicaoRepository.findById(id).orElse(null);
    }

}
