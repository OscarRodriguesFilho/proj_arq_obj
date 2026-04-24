package br.insper.minispotify.repository;

import br.insper.minispotify.entity.Album;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface AlbumRepository extends JpaRepository<Album, Long> {
    List<Album> findAllByAtivoTrue();
    Optional<Album> findByIdAndAtivoTrue(Long id);
}