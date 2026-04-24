package br.insper.minispotify.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "artistas")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Artista {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    private String generoMusical;

    private String paisOrigem;

    private boolean ativo;

    @OneToMany(mappedBy = "artista")
    @Builder.Default
    private List<Album> albuns = new ArrayList<>();

    @OneToMany(mappedBy = "artista")
    @Builder.Default
    private List<Musica> musicas = new ArrayList<>();
}