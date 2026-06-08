package com.example.treino.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.treino.models.Pais;

@Repository
public interface PaisRepository extends JpaRepository<Pais, Long> {

}
