package br.insper.minispotify.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "musicas")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Musica {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;

    private Integer duracaoSegundos;

    private Integer numeroFaixa;

    @ManyToOne
    @JoinColumn(name = "album_id", nullable = false)
    private Album album;

    @ManyToOne
    @JoinColumn(name = "artista_id", nullable = false)
    private Artista artista;

    private Long totalReproducoes;

    private boolean ativo;

    @ManyToMany(mappedBy = "musicas")
    @Builder.Default
    private Set<Playlist> playlists = new HashSet<>();

    @OneToMany(mappedBy = "musica")
    private List<Curtida> curtidas;
}