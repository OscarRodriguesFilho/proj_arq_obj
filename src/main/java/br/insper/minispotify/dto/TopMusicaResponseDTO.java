package br.insper.minispotify.dto;

public record TopMusicaResponseDTO(
        String tituloMusica,
        String nomeArtista,
        Long totalReproducoes
) {
}