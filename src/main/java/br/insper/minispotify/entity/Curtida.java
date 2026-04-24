package br.insper.minispotify.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "curtidas")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Curtida {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime dataCurtida;

    private boolean ativo;

    @ManyToOne
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;

    @ManyToOne
    @JoinColumn(name = "musica_id", nullable = false)
    private Musica musica;
}