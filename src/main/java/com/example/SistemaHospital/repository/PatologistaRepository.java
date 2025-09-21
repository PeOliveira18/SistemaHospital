package com.example.SistemaHospital.repository;

import com.example.SistemaHospital.entities.PacienteEntity;
import com.example.SistemaHospital.entities.PatologistaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PatologistaRepository extends JpaRepository<PatologistaEntity, Integer> {
    List<PacienteEntity> findAllByNomeContainingIgnoreCase(String nome);
}
