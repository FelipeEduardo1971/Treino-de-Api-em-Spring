package com.example.treino.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class EmpresaResponse {

  private Long idEmpresa;
  private String razaoSocial;
  private String nomeFantasia;
  private String cnpj;
  private String telefoneEmpresa;
  private String emailEmpresa;
}
