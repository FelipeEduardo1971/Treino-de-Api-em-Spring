package com.example.treino.dto;


import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PessoaResponse {

  private Long idPessoa;
  private String nomePessoa;
  private String documento;
  private Date dtNascimento;
  private String telefone;
  private String email;
  
}
