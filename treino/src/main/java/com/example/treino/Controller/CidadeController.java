package com.example.treino.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.treino.dto.endereco.CidadeResponse;
import com.example.treino.models.Cidade;
import com.example.treino.services.CidadeService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/api/cidade")
@CrossOrigin("*")
@Tag(name = "Cidade", description = "URI para as cidades de endereço")
public class CidadeController {

  @Autowired
  private CidadeService cidadeService;

  @GetMapping("/get")
  @Operation(summary = "Busca de cidades", description = "Encontra as cidade salvas no banco de dados")
  @ApiResponses(value = {@ApiResponse(responseCode = "200", description = "Busca de cidades efetuada com sucesso", content = @Content(mediaType = "application/json")),
                         @ApiResponse(responseCode = "404", description = "Cidades não encontradas", content = @Content(mediaType = "application/json"))
  })
  public ResponseEntity<List<CidadeResponse>> get(@RequestParam String query, @RequestParam Long idEstado){
      
    List<CidadeResponse> cidadeResponses = cidadeService.get(query, idEstado);
    if(cidadeResponses.isEmpty()){
      return ResponseEntity.notFound().build();
    }
    return ResponseEntity.ok(cidadeResponses);
  }

  @GetMapping("/get/{id}")
  @Operation(summary = "Busca de cidade por ID", description = "Encontra a cidade referente ao Id")
  @ApiResponses(value = {@ApiResponse(responseCode = "200", description = "Busca de cidade efetuada com sucesso", content = @Content(mediaType = "application/json")),
                         @ApiResponse(responseCode = "404", description = "Cidade não encontrada", content = @Content(mediaType = "application/json"))
  })
  public ResponseEntity<Cidade> getId(@PathVariable Long id){
    Cidade cidade =  cidadeService.getId(id);

      if(cidade != null){
        return ResponseEntity.ok(cidade);
      }else{
        return ResponseEntity.notFound().build();
      }
  }
}
