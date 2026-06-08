package com.example.treino.repositories;

import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.treino.models.Endereco;
import com.example.treino.models.Pessoa;

@Repository
public interface PessoaRepository extends JpaRepository<Pessoa, Long> {

  List<Pessoa> findAllByEndereco(Endereco endereco, Sort sort);
}
