package com.example.treino.dto.endereco;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class EstadoResponse {

  private Long idEstado;
  private String nomeEstado;
  private String siglaEstado;
}
