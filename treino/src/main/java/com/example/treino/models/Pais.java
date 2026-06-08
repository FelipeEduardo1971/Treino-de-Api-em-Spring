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
public class Pais {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long idPais;
  @Column(nullable = false)
  @NotEmpty(message = "O país é obrigatório")
  private String nomePais;
  @Column(nullable = false)
  @NotEmpty(message = "A sigla do país é obrigatória")
  private String siglaPais;
  @Column(nullable = false, updatable = false)
  private LocalDateTime dtRecord;
  @Column(nullable = false)
  private LocalDateTime dtUpdate;

}
