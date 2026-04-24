package br.insper.minispotify.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record AlbumRequestDTO(
        @NotBlank String titulo,
        @NotNull LocalDate dataLancamento,
        @NotNull Long artistaId
) {
}