package com.example.treino.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.treino.dto.endereco.EnderecoRequest;
import com.example.treino.models.Endereco;
import com.example.treino.services.CidadeService;
import com.example.treino.services.EnderecoService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;


@RestController
@RequestMapping("/api/endereco")
@CrossOrigin("*")
@Tag(name = "Endereco", description = "URI para endereços salvos no banco de dados")
public class EnderecoController {

  @Autowired
  private EnderecoService enderecoService;

  @Autowired
  private CidadeService cidadeService;

  @PutMapping("/put/{id}")
  @Operation(summary = "Atualizar endereço pelo ID", description = "Realiza a atialização de um endereço pelo ID")
  @ApiResponses(value = {@ApiResponse(responseCode = "200", description = "Endereço atualizado com sucesso", content = @Content(mediaType = "application/json")),
                        @ApiResponse(responseCode = "400", description = "Erro ao atualizar endereço", content = @Content(mediaType = "application/json"))
})
  public ResponseEntity<String> putMethodName(@PathVariable Long id, @RequestBody EnderecoRequest enderecoRequest) {
      Endereco endereco = enderecoService.getId(id);

      endereco.setCEP(enderecoRequest.getCep());
      endereco.setBairro(enderecoRequest.getBairro());
      endereco.setNumero(enderecoRequest.getNumero());
      endereco.setComplemento(enderecoRequest.getComplemento());
      endereco.setLogradouro(enderecoRequest.getLogradouro());
      endereco.setCidade(cidadeService.getId(enderecoRequest.getCidadeId()));
      String retorno = enderecoService.put(endereco);

      if(retorno.startsWith("Erro")){
        return ResponseEntity.badRequest().body(retorno);
      }
      return ResponseEntity.ok(retorno);
  }

}
