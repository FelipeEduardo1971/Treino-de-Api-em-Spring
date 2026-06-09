package com.example.treino.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.example.treino.dto.endereco.EnderecoResponse;
import com.example.treino.models.Cidade;
import com.example.treino.models.Endereco;
import com.example.treino.repositories.CidadeRepository;
import com.example.treino.repositories.EnderecoRepository;

@Service
public class EnderecoService {

  @Autowired
  private EnderecoRepository enderecoRepository;

  @Autowired
  private CidadeRepository cidadeRepository;

  public List<EnderecoResponse> get(String query, Long idCidade){
    Sort sort = Sort.by(Sort.Direction.ASC, "logradouro");
    Cidade cidade = cidadeRepository.findById(idCidade).orElse(null);
    List<Endereco> enderecos = enderecoRepository.findAllByCidade(cidade, sort);
    String lowerCaseQuery = query.toLowerCase();

    return enderecos.stream().filter(enderecosResponse ->{boolean matches = enderecosResponse.getLogradouro().toLowerCase().contains(lowerCaseQuery);
      return matches;
    }).map(enderecosResponse -> new EnderecoResponse(enderecosResponse.getIdEndereco(), enderecosResponse.getLogradouro(), enderecosResponse.getNumero(), enderecosResponse.getComplemento(), enderecosResponse.getBairro(), enderecosResponse.getCEP())).collect(Collectors.toList());
  }
}
