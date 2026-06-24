package com.example.treino.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.treino.dto.endereco.PaisResponse;
import com.example.treino.models.Pais;
import com.example.treino.services.PaisService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/api/pais")
@CrossOrigin("*")
@Tag(name = "País", description = "URI Expostos para países de endereco")
public class PaisController {

  @Autowired
  private PaisService paisService;

  @GetMapping("get")
  @Operation(summary = "Busca de países",
             description = "Encontre os países salvos")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "Consulta realizada com sucesso",
                 content = @Content(mediaType = "application/json")),
    @ApiResponse(responseCode = "404", description = "Países não encotrado",
      content = @Content(mediaType = "application/json")
    )
  })
  public ResponseEntity<List<PaisResponse>> get(@RequestParam String query) {
    
    List<PaisResponse> paisResponses = paisService.get(query);

    if(paisResponses.isEmpty()){
      return ResponseEntity.notFound().build();
    }
    return ResponseEntity.ok(paisResponses);
  }
  

  @GetMapping("get/{id}")
  @Operation(summary = "Busca de pais", description = "Encontra as paiss salva no banco de dados")
  @ApiResponses(value = {@ApiResponse(responseCode = "200", description = "Consulta realizada com sucesso", content = @Content(mediaType = "application/json")),
    @ApiResponse(responseCode = "404", description = "Nenhuma pais encontrada", content = @Content(mediaType = "application/json"))
  })
  public ResponseEntity<Pais> getId(@PathVariable Long id) {
      Pais pais = paisService.getId(id);

      if(pais != null){
        return ResponseEntity.ok(pais);
      }else{
        return ResponseEntity.notFound().build();
      }
  }
}
