package br.insper.minispotify.dto;

import br.insper.minispotify.enums.TipoPlano;

import java.time.LocalDateTime;

public record UsuarioResponseDTO(
        Long id,
        String nome,
        String email,
        TipoPlano tipoPlano,
        boolean ativo,
        LocalDateTime dataCriacao
) {
}