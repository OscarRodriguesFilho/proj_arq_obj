package br.insper.minispotify.dto;

import java.time.LocalDateTime;

public record CurtidaResponseDTO(
        Long id,
        Long usuarioId,
        String usuarioNome,
        Long musicaId,
        String musicaTitulo,
        LocalDateTime dataCurtida,
        boolean ativo
) {
}