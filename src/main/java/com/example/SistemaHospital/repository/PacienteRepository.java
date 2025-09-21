package com.example.SistemaHospital.repository;

import com.example.SistemaHospital.entities.PacienteEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PacienteRepository extends JpaRepository<PacienteEntity, Integer> {
    List<PacienteEntity> findAllByNomeContainingIgnoreCase(String nome);

}
