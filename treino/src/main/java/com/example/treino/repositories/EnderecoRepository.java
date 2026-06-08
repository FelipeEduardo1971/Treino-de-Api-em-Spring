package com.example.treino.repositories;

import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.treino.models.Cidade;
import com.example.treino.models.Endereco;

@Repository
public interface EnderecoRepository extends JpaRepository<Endereco, Long> {

  List<Endereco> findAllByCidade(Cidade cidade, Sort sort);
}
