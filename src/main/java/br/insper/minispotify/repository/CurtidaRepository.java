package br.insper.minispotify.repository;

import br.insper.minispotify.entity.Curtida;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CurtidaRepository extends JpaRepository<Curtida, Long> {
    List<Curtida> findAllByAtivoTrue();
    Optional<Curtida> findByIdAndAtivoTrue(Long id);
    boolean existsByUsuarioIdAndMusicaIdAndAtivoTrue(Long usuarioId, Long musicaId);
}