package com.example.treino.models;

import java.time.LocalDateTime;
import java.util.Date;

import jakarta.persistence.*;
import jakarta.persistence.ManyToMany;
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
public class Pessoa {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long idPessoa;

  @Column(nullable = false)
  @NotEmpty(message = "O nome é obrigatório")
  private String nomePessoa;

  @Column(nullable = false)
  @NotEmpty(message = "O documento é obrigatório")
  private String documento;

  @Column(nullable = false)
  @NotEmpty(message = "A data de nascimento é obrigatória")
  private Date dtNascimento;

  @Column(nullable = false)
  @NotEmpty(message = "O telefone é obrigatório")
  private String telefone;

  @Column(nullable = false)
  @NotEmpty(message = "O e-mail é obrigatório")
  private String email;

  @ManyToMany
  @JoinColumn(name = "idEndereco", nullable = false)
  private Endereco endereco;

  @Column(nullable = false, updatable = false)
  private LocalDateTime dtRecord;

  @Column(nullable = false)
  private LocalDateTime dtUpdate;

}
