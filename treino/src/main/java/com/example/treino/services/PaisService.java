package com.example.treino.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.example.treino.dto.endereco.PaisResponse;
import com.example.treino.models.Pais;
import com.example.treino.repositories.PaisRepository;

@Service
public class PaisService {

  @Autowired
  private PaisRepository paisRepository;

    public Pais getId(Long id){
    return paisRepository.findById(id).orElse(null);
  }

  public List<PaisResponse> get(String query){
    Sort sort = Sort.by(Sort.Direction.ASC, "nomePais");
    List<Pais> paises = paisRepository.findAll(sort);
    String lowerCaseQuery = query.toLowerCase();

    return paises.stream().filter(paisesResponse ->{boolean matches = paisesResponse.getNomePais().toLowerCase().contains(lowerCaseQuery);
      return matches;
    }).map(paisesResponse -> new PaisResponse(paisesResponse.getIdPais(), paisesResponse.getNomePais(), paisesResponse.getSiglaPais())).collect(Collectors.toList());
  }

}
