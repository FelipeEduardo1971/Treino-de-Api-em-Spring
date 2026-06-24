package com.example.treino.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.treino.models.Empresa;

@Repository
public interface EmpresaRepository extends JpaRepository<Empresa, Long>{

  boolean existsByCnpj(String cnpj);
}
