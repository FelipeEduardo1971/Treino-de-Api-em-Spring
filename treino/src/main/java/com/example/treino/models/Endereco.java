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
public class Endereco {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long idEndereco;

  @Column(nullable = false)
  @NotEmpty(message="Logradouro é obrigatório")
  private String Logradouro;

  @Column(nullable = false)
  @NotEmpty(message="Número é obrigatório")
  private int numero;

  @Column
  private String complemento;

  @Column(nullable = false)
  @NotEmpty(message="Bairro é obrigatório")
  private String bairro;

  @Column(nullable = false)
  @NotEmpty(message = "CEP é obrigatório")
  private String CEP;

  @ManyToOne
  @JoinColumn(name = "idCidade", nullable = false)
  private Cidade cidade;

  @Column(nullable = false, updatable = false)
  private LocalDateTime dtRecord;  

  @Column(nullable = false)
  private LocalDateTime dtUpdate;
}
