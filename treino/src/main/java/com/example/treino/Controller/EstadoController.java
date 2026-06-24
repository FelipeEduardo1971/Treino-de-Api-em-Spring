package com.example.treino.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.treino.services.EstadoService;
import com.example.treino.dto.endereco.EstadoResponse;
import com.example.treino.models.Estado;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/api/estado")
@CrossOrigin("*")
@Tag(name = "Estado", description = "URI para os estados de endereço")
public class EstadoController {

  @Autowired
  private EstadoService estadoService;

  @GetMapping("/get")
  @Operation(summary = "Busca de Estados", description = "Encontra os estados salvos no banco de dados")
  @ApiResponses(value = {@ApiResponse(responseCode = "200", description = "Consulta efetuada com sucesso", content = @Content(mediaType = "application/json")),
                         @ApiResponse(responseCode = "404", description = "Estados não encontrados", content = @Content(mediaType = "applicatio/json"))
  })
  public ResponseEntity<List<EstadoResponse>> get(@RequestParam String query, @RequestParam Long idPais){

    List<EstadoResponse> estadoResponses = estadoService.get(query, idPais);
    if(estadoResponses.isEmpty()){
      return ResponseEntity.notFound().build();
    }
      return ResponseEntity.ok(estadoResponses);
  }

   @GetMapping("/get/{id}")
  @Operation(summary = "Busca de Estado por Id", description = "Encontra o estado referente ao id")
  @ApiResponses(value = {@ApiResponse(responseCode = "200", description = "Consulta efetuada com sucesso", content = @Content(mediaType = "application/json")),
                         @ApiResponse(responseCode = "404", description = "Estado não encontrado", content = @Content(mediaType = "applicatio/json"))
  })
  public ResponseEntity<Estado> getId(@PathVariable Long id){
      Estado estado = estadoService.getId(id);

      if(estado != null){
        return ResponseEntity.ok(estado);
      }else{
        return ResponseEntity.notFound().build();
      }

  }
}
