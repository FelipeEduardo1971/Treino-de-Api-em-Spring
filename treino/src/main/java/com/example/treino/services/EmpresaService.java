package com.example.treino.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.example.treino.dto.EmpresaResponse;
import com.example.treino.models.Empresa;
import com.example.treino.models.Endereco;
import com.example.treino.repositories.EmpresaRepository;
import com.example.treino.repositories.EnderecoRepository;

@Service
public class EmpresaService {

  @Autowired
  private EmpresaRepository empresaRepository;

  public Empresa getId(Long id){
    return empresaRepository.findById(id).orElse(null);
  }

  public boolean getCnpj(String cnpj){
    return empresaRepository.existsByCnpj(cnpj);
  }

  public String put(Empresa empresa){

    try{
      empresaRepository.save(empresa);
      return "Empresa atualizada com sucesso";
    }catch(Exception e){
      return "Erro ao atualizar empresa";
    }
  }

}
