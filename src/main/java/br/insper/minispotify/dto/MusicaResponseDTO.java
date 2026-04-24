package br.insper.minispotify.dto;

public record MusicaResponseDTO(
        Long id,
        String titulo,
        Integer duracaoSegundos,
        Integer numeroFaixa,
        boolean ativo,
        Long albumId,
        String albumTitulo,
        Long artistaId,
        String artistaNome,
        Long totalReproducoes
) {
}