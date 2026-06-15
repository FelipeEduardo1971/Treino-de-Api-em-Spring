package com.example.treino.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.example.treino.dto.endereco.CidadeResponse;
import com.example.treino.models.Cidade;
import com.example.treino.models.Estado;
import com.example.treino.repositories.CidadeRepository;
import com.example.treino.repositories.EstadoRepository;

@Service
public class CidadeService {

  @Autowired
  private CidadeRepository cidadeRepository;

  @Autowired
  private EstadoRepository estadoRepository;

  public List<CidadeResponse> get(String query, Long idEstado){

    Sort sort = Sort.by(Sort.Direction.ASC, "nomeCidade");
    Estado estado = estadoRepository.findById(idEstado).orElse(null);
    List<Cidade> cidades = cidadeRepository.findAllByEstado(estado, sort);
    String lowerCaseQuery = query.toLowerCase();

    return cidades.stream().filter(cidadesResponse ->{boolean matches = cidadesResponse.getNomeCidade().toLowerCase().contains(lowerCaseQuery);
      return matches;
    }).map(cidadesResponse -> new CidadeResponse(cidadesResponse.getIdCidade(), cidadesResponse.getNomeCidade(), cidadesResponse.getCdIbge())).collect(Collectors.toList());
  }

  public Cidade getId(Long id){
    return cidadeRepository.findById(id).orElse(null);
  }

}
