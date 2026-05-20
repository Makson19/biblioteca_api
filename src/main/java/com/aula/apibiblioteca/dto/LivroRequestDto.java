package com.aula.apibiblioteca.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record LivroRequestDto(
  @NotBlank(message="Título não pode ser vazio!") String titulo,
  @NotBlank(message="Autor não pode ser vazio!") String autor,
  @NotNull(message="Quantidade não pode ser nulo ou vazio!") @Positive(message="Quantidade deve ter um número maior que zero!") Integer quantidade
) {

}
