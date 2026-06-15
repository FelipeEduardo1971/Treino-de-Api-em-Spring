package com.example.treino.models;

import java.time.LocalDateTime;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Empresa {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long idEmpresa;

  @Column(nullable = false)
  @NotEmpty(message = "A razão social é obrigatória")
  private String razaoSocial;

  @Column(nullable = false)
  @NotEmpty(message = "O nome fantasia é obrigatório")
  private String nomeFantasia;

  @Column(nullable = false)
  @NotEmpty(message = "O CNPJ é obrigatório")
  private String cnpj;

  @Column(nullable = false)
  @NotEmpty(message = "O telefone é obrigatório")
  private String telefoneEmpresa;

  @Column(nullable = false)
  @NotEmpty(message = "o e-mail é obrigatório")
  private String emailEmpresa;

  @ManyToOne
  @JoinColumn(name = "idEndereco", nullable = false)
  private Endereco endereco;

  @Column(nullable = false, updatable = false)
  private LocalDateTime dtRecord;

  @Column(nullable = false)
  private LocalDateTime dtUpdate;
}
