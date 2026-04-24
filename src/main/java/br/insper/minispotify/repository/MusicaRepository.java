package br.insper.minispotify.repository;

import br.insper.minispotify.dto.TopMusicaResponseDTO;
import br.insper.minispotify.entity.Musica;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface MusicaRepository extends JpaRepository<Musica, Long> {
    List<Musica> findAllByAtivoTrue();
    Optional<Musica> findByIdAndAtivoTrue(Long id);

    @Query("""
           select new br.insper.minispotify.dto.TopMusicaResponseDTO(m.titulo, a.nome, m.totalReproducoes)
           from Musica m
           join m.artista a
           where m.ativo = true and a.ativo = true
           order by m.totalReproducoes desc
           """)
    List<TopMusicaResponseDTO> buscarTopMusicas(Pageable pageable);
}