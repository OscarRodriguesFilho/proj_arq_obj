package br.insper.minispotify.dto;

import br.insper.minispotify.enums.TipoPlano;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record UsuarioRequestDTO(
        @NotBlank String nome,
        @NotBlank @Email String email,
        @NotNull TipoPlano tipoPlano
) {
}