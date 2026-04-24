package br.insper.minispotify.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record MusicaRequestDTO(
        @NotBlank String titulo,
        @NotNull @Positive Integer duracaoSegundos,
        @NotNull @Positive Integer numeroFaixa,
        @NotNull Long albumId,
        @NotNull Long artistaId
) {
}