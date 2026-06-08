package com.example.treino.repositories;

import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.treino.models.Estado;
import com.example.treino.models.Pais;

@Repository
public interface EstadoRepository extends JpaRepository<Estado, Long> {

  List<Estado> findAllByPais(Pais pais, Sort sort);
}
