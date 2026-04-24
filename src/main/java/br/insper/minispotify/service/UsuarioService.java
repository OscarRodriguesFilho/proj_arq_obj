package br.insper.minispotify.service;

import br.insper.minispotify.dto.UsuarioRequestDTO;
import br.insper.minispotify.dto.UsuarioResponseDTO;
import br.insper.minispotify.entity.Usuario;
import br.insper.minispotify.exception.BusinessException;
import br.insper.minispotify.exception.NotFoundException;
import br.insper.minispotify.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public UsuarioResponseDTO criar(UsuarioRequestDTO dto) {
        if (usuarioRepository.existsByEmail(dto.email())) {
            throw new BusinessException("Já existe usuário com esse email");
        }

        Usuario usuario = Usuario.builder()
                .nome(dto.nome())
                .email(dto.email())
                .tipoPlano(dto.tipoPlano())
                .ativo(true)
                .dataCriacao(LocalDateTime.now())
                .build();

        return toResponse(usuarioRepository.save(usuario));
    }

    public List<UsuarioResponseDTO> listar() {
        return usuarioRepository.findAllByAtivoTrue().stream().map(this::toResponse).toList();
    }

    public UsuarioResponseDTO buscarPorId(Long id) {
        return toResponse(buscarEntidadeAtiva(id));
    }

    public UsuarioResponseDTO atualizar(Long id, UsuarioRequestDTO dto) {
        Usuario usuario = buscarEntidadeAtiva(id);

        usuario.setNome(dto.nome());
        usuario.setEmail(dto.email());
        usuario.setTipoPlano(dto.tipoPlano());

        return toResponse(usuarioRepository.save(usuario));
    }

    public void deletar(Long id) {
        Usuario usuario = buscarEntidadeAtiva(id);
        usuario.setAtivo(false);
        usuarioRepository.save(usuario);
    }

    public Usuario buscarEntidadeAtiva(Long id) {
        return usuarioRepository.findByIdAndAtivoTrue(id)
                .orElseThrow(() -> new NotFoundException("Usuário não encontrado"));
    }

    private UsuarioResponseDTO toResponse(Usuario usuario) {
        return new UsuarioResponseDTO(
                usuario.getId(),
                usuario.getNome(),
                usuario.getEmail(),
                usuario.getTipoPlano(),
                usuario.isAtivo(),
                usuario.getDataCriacao()
        );
    }
}