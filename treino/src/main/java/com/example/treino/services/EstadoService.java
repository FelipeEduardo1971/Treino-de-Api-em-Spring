package com.example.treino.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.example.treino.dto.endereco.EstadoResponse;
import com.example.treino.models.Estado;
import com.example.treino.models.Pais;
import com.example.treino.repositories.EstadoRepository;
import com.example.treino.repositories.PaisRepository;

@Service
public class EstadoService {

  @Autowired
  private EstadoRepository estadoRepository;

  @Autowired
  private PaisRepository paisRepository;

  public Estado getId(Long id){
    return estadoRepository.findById(id).orElse(null);
  }

  public List<EstadoResponse> get(String query, Long idPais){
    Sort sort = Sort.by(Sort.Direction.ASC, "nomeEstado");
    Pais pais = paisRepository.findById(idPais).orElse(null);
    List<Estado> estados = estadoRepository.findAllByPais(pais, sort);
    String lowerCaseQuery = query.toLowerCase();

    return estados.stream().filter(estadosResponse ->{boolean matches = estadosResponse.getNomeEstado().toLowerCase().contains(lowerCaseQuery);
      return matches;
    }).map(estadosResponse -> new EstadoResponse(estadosResponse.getIdEstado(), estadosResponse.getNomeEstado(), estadosResponse.getSiglaEstado())).collect(Collectors.toList());
  }
}
