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

  @Autowired
  private EnderecoRepository enderecoRepository;

  public List<EmpresaResponse> get(String query, Long idEndereco){
    
    Sort sort = Sort.by(Sort.Direction.ASC, "razaoSocial");
    Endereco endereco = enderecoRepository.findById(idEndereco).orElse(null);
    List<Empresa> empresas = empresaRepository.findAllByEndereco(endereco, sort);
    String lowerCaseQuery = query.toLowerCase();
    
    return empresas.stream().filter(empresasResponse ->{boolean matches = empresasResponse.getRazaoSocial().toLowerCase().contains(lowerCaseQuery);
      return matches;
    }).map(empresasResponse -> new EmpresaResponse(empresasResponse.getIdEmpresa(), empresasResponse.getRazaoSocial(), empresasResponse.getNomeFantasia(), empresasResponse.getCnpj(), empresasResponse.getTelefoneEmpresa(), empresasResponse.getEmailEmpresa())).collect(Collectors.toList());
  } 
}
