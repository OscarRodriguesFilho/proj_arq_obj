package br.insper.minispotify.repository;

import br.insper.minispotify.entity.Artista;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ArtistaRepository extends JpaRepository<Artista, Long> {
    List<Artista> findAllByAtivoTrue();
    Optional<Artista> findByIdAndAtivoTrue(Long id);
}