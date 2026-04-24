package br.insper.minispotify.dto;

import java.time.LocalDateTime;
import java.util.List;

public record PlaylistResponseDTO(
        Long id,
        String nome,
        boolean publica,
        boolean ativo,
        LocalDateTime dataCriacao,
        Long usuarioId,
        String usuarioNome,
        List<MusicaResumoDTO> musicas
) {
}