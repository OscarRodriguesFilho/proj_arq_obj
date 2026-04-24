package br.insper.minispotify.dto;

import java.time.LocalDate;

public record AlbumResponseDTO(
        Long id,
        String titulo,
        LocalDate dataLancamento,
        boolean ativo,
        Long artistaId,
        String artistaNome
) {
}