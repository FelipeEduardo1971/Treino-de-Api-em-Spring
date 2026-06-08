package com.example.treino.dto.endereco;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class EnderecoResponse {
  private Long idEndereco;
  private String logradouro;
  private int numero;
  private String complemento;
  private String bairro;
  private String cep;
}
