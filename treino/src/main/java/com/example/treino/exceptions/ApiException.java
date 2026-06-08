package com.example.treino.exceptions;

import java.util.Arrays;
import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ApiException {

  private List<String> errorList;

  public ApiException(String message){
    errorList = Arrays.asList(message);
  }

  public ApiException(List<String> errorsList){
    this.errorList = errorsList;
  }
}
