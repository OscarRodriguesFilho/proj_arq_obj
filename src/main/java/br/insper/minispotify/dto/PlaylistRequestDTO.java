package br.insper.minispotify.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record PlaylistRequestDTO(
        @NotBlank String nome,
        @NotNull Boolean publica,
        @NotNull Long usuarioId
) {
}