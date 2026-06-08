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
public class Estado {

  @Id
  @GeneratedValue(strategy  = GenerationType.IDENTITY)
  private Long idEstado;

  @Column
  @NotEmpty(message = "O estado é obrigatório.")
  private String nomeEstado;
  @Column
  @NotEmpty(message = "A sigla do estado é obrigatória.")
  private String siglaEstado;
  @ManyToOne
  @JoinColumn(name="idPais", nullable=false)
  private Pais paisEstado;
  @Column(nullable = false, updatable = false)
  private LocalDateTime dtRecord;
  @Column(nullable = false)
  private LocalDateTime dtUpdate;

}
