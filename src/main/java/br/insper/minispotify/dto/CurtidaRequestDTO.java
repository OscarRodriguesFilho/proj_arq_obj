package br.insper.minispotify.dto;

import jakarta.validation.constraints.NotNull;

public record CurtidaRequestDTO(
        @NotNull Long usuarioId,
        @NotNull Long musicaId
) {
}