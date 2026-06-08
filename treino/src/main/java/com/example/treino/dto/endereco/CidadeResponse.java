package com.example.treino.dto.endereco;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CidadeResponse {

  private Long idCidade;
  private String nomeCidade;
  private int cdIbge;
}
