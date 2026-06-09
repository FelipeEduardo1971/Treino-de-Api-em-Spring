package com.example.treino.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.example.treino.dto.PessoaResponse;
import com.example.treino.models.Endereco;
import com.example.treino.models.Pessoa;
import com.example.treino.repositories.EnderecoRepository;
import com.example.treino.repositories.PessoaRepository;

@Service
public class PessoaService {

  @Autowired
  private PessoaRepository pessoaRepository;

  @Autowired
  private EnderecoRepository enderecoRepository;

  public List<PessoaResponse> get(String query, Long idEndereco){
    
    Sort sort = Sort.by(Sort.Direction.ASC, "nomePessoa");
    Endereco endereco = enderecoRepository.findById(idEndereco).orElse(null);
    List<Pessoa> pessoas = pessoaRepository.findAllByEndereco(endereco, sort);
    String lowerCaseQuery = query.toLowerCase();
    return pessoas.stream().filter(pessoasResponse ->{boolean matches = pessoasResponse.getNomePessoa().toLowerCase().contains(lowerCaseQuery);
      return matches;
    }).map(pessoasResponse -> new PessoaResponse(pessoasResponse.getIdPessoa(), pessoasResponse.getNomePessoa(),  pessoasResponse.getDocumento(), pessoasResponse.getDtNascimento(), pessoasResponse.getTelefone(), pessoasResponse.getEmail())).collect(Collectors.toList());
  }

}
