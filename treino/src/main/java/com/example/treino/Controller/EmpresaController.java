package com.example.treino.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.treino.dto.EmpresaResponse;
import com.example.treino.models.Empresa;
import com.example.treino.services.EmpresaService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController
@RequestMapping("/api/empresas")
@CrossOrigin("*")
@Tag(name = "Empresa", description = "URI para as empresas cadastradas no banco de dados")
public class EmpresaController {

  @Autowired
  private EmpresaService empresaService;

  @GetMapping("get/{id}")
  @Operation(summary = "Busca de empresa", description = "Encontra as empresas salva no banco de dados")
  @ApiResponses(value = {@ApiResponse(responseCode = "200", description = "Consulta realizada com sucesso", content = @Content(mediaType = "applicatio/json")),
    @ApiResponse(responseCode = "404", description = "Nenhuma empresa encontrada", content = @Content(mediaType = "application/json"))
  })
  public ResponseEntity<Empresa> getId(@PathVariable Long id) {
      Empresa empresa = empresaService.getId(id);

      if(empresa != null){
        return ResponseEntity.ok(empresa);
      }else{
        return ResponseEntity.notFound().build();
      }
  }

  @PutMapping("put/{id}")
  @Operation(summary = "Atualização de empresa", description = "Atualizar dados de empresa")
  @ApiResponses(value = {@ApiResponse(responseCode = "200", description = "Atualizado com sucesso", content = @Content(mediaType = "application/json")),
    @ApiResponse(responseCode = "404", description = "Erro ao atualizar empresa", content = @Content(mediaType = "application/json"))})
  public ResponseEntity<String> put(@PathVariable Long id, @RequestBody EmpresaResponse empresaResponse) {
      Empresa empresa = empresaService.getId(id);

      empresa.setCnpj(empresaResponse.getCnpj());
      empresa.setNomeFantasia(empresaResponse.getNomeFantasia());
      empresa.setRazaoSocial(empresaResponse.getRazaoSocial());
      empresa.setTelefoneEmpresa(empresaResponse.getTelefoneEmpresa());
      empresa.setEmailEmpresa(empresaResponse.getEmailEmpresa());

      String retorno = empresaService.put(empresa);

      if(retorno.startsWith("Erro")){
        return ResponseEntity.badRequest().body(retorno);
      }
      return ResponseEntity.ok(retorno);
  }
  

}
