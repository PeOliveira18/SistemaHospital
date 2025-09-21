package com.example.SistemaHospital.repository;

import com.example.SistemaHospital.entities.MedicaoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MedicaoRepository extends JpaRepository<MedicaoEntity, Integer> {
    List<MedicaoEntity> findAllByLarguraContainingIgnoreCase(String largura);

}
