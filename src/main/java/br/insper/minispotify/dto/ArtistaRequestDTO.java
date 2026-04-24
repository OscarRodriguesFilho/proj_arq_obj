package br.insper.minispotify.dto;

import jakarta.validation.constraints.NotBlank;

public record ArtistaRequestDTO(
        @NotBlank String nome,
        @NotBlank String generoMusical,
        @NotBlank String paisOrigem
) {
}