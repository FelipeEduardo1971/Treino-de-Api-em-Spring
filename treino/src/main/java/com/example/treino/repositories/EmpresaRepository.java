package com.example.treino.repositories;

import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.treino.models.Empresa;
import com.example.treino.models.Endereco;

@Repository
public interface EmpresaRepository extends JpaRepository<Empresa, Long>{

  List<Empresa> findAllByEndereco(Endereco endereco, Sort sort);
}
