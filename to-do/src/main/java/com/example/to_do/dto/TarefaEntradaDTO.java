package com.example.to_do.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

import java.time.LocalDateTime;

@Builder
public record TarefaEntradaDTO(@NotBlank @Email String emailUsuario,
                               @NotBlank String titulo,
                               @NotBlank String descricao,
                               @NotNull @Future LocalDateTime terminaEm) {
}
