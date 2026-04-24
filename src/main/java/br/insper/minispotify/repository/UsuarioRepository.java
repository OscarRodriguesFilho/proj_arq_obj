package br.insper.minispotify.repository;

import br.insper.minispotify.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    List<Usuario> findAllByAtivoTrue();
    Optional<Usuario> findByIdAndAtivoTrue(Long id);
    boolean existsByEmail(String email);
}