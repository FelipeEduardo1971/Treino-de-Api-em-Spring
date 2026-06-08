package com.example.treino.models;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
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
public class Cidade {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long idCidade;
  
  @Column(nullable = false)
  @NotEmpty(message = "A cidade é obrigatória")
  private String nomeCidade;
  
  @Column(nullable = false)
  @NotEmpty(message = "O Código IBGE da cidade é obrigatório")
  private int cdIbge;
  
  @ManyToOne
  @JoinColumn(name = "idEstado", nullable = false)
  private Estado estado;
  
  @Column(nullable = false)
  private LocalDateTime dtRecord;
  
  @Column(nullable = false)
  private LocalDateTime dtUpdate;
  

}
