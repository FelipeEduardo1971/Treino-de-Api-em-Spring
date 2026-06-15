package com.example.treino.services;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.treino.models.Endereco;
import com.example.treino.repositories.EnderecoRepository;

@Service
public class EnderecoService {

  @Autowired
  private EnderecoRepository enderecoRepository;

  public Endereco getId(Long id){
    return enderecoRepository.findById(id).orElse(null);
  }

  public String put(Endereco endereco){
    try{
      enderecoRepository.save(endereco);
      return "Sucesso ao atualizar";
    }catch (Exception e){
      return "Erro ao atualizar";
    }
  }
}
