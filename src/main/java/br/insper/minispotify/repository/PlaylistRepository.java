package br.insper.minispotify.repository;

import br.insper.minispotify.entity.Playlist;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PlaylistRepository extends JpaRepository<Playlist, Long> {
    List<Playlist> findAllByAtivoTrue();
    Optional<Playlist> findByIdAndAtivoTrue(Long id);
}