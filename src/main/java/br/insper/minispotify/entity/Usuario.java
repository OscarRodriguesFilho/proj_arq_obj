package br.insper.minispotify.entity;

import br.insper.minispotify.enums.TipoPlano;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "usuarios")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    @Column(unique = true, nullable = false)
    private String email;

    @Enumerated(EnumType.STRING)
    private TipoPlano tipoPlano;

    private boolean ativo;

    private LocalDateTime dataCriacao;

    @OneToMany(mappedBy = "usuario")
    @Builder.Default
    private List<Playlist> playlists = new ArrayList<>();

    @OneToMany(mappedBy = "usuario")
    @Builder.Default
    private List<Curtida> curtidas = new ArrayList<>();
}