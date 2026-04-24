package br.insper.minispotify.dto;

public record ArtistaResponseDTO(
        Long id,
        String nome,
        String generoMusical,
        String paisOrigem,
        boolean ativo
) {
}