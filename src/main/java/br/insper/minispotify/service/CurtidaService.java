package br.insper.minispotify.service;

import br.insper.minispotify.dto.CurtidaRequestDTO;
import br.insper.minispotify.dto.CurtidaResponseDTO;
import br.insper.minispotify.entity.Curtida;
import br.insper.minispotify.entity.Musica;
import br.insper.minispotify.entity.Usuario;
import br.insper.minispotify.exception.BusinessException;
import br.insper.minispotify.exception.NotFoundException;
import br.insper.minispotify.repository.CurtidaRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class CurtidaService {

    private final CurtidaRepository curtidaRepository;
    private final UsuarioService usuarioService;
    private final MusicaService musicaService;

    public CurtidaService(CurtidaRepository curtidaRepository,
                          UsuarioService usuarioService,
                          MusicaService musicaService) {
        this.curtidaRepository = curtidaRepository;
        this.usuarioService = usuarioService;
        this.musicaService = musicaService;
    }

    public CurtidaResponseDTO criar(CurtidaRequestDTO dto) {
        Usuario usuario = usuarioService.buscarEntidadeAtiva(dto.usuarioId());
        Musica musica = musicaService.buscarEntidadeAtiva(dto.musicaId());

        if (curtidaRepository.existsByUsuarioIdAndMusicaIdAndAtivoTrue(dto.usuarioId(), dto.musicaId())) {
            throw new BusinessException("Esse usuário já curtiu essa música");
        }

        Curtida curtida = Curtida.builder()
                .usuario(usuario)
                .musica(musica)
                .dataCurtida(LocalDateTime.now())
                .ativo(true)
                .build();

        return toResponse(curtidaRepository.save(curtida));
    }

    public List<CurtidaResponseDTO> listar() {
        return curtidaRepository.findAllByAtivoTrue().stream().map(this::toResponse).toList();
    }

    public CurtidaResponseDTO buscarPorId(Long id) {
        return toResponse(buscarEntidadeAtiva(id));
    }

    public CurtidaResponseDTO atualizar(Long id, CurtidaRequestDTO dto) {
        Curtida curtida = buscarEntidadeAtiva(id);
        Usuario usuario = usuarioService.buscarEntidadeAtiva(dto.usuarioId());
        Musica musica = musicaService.buscarEntidadeAtiva(dto.musicaId());

        curtida.setUsuario(usuario);
        curtida.setMusica(musica);

        return toResponse(curtidaRepository.save(curtida));
    }

    public void deletar(Long id) {
        Curtida curtida = buscarEntidadeAtiva(id);
        curtida.setAtivo(false);
        curtidaRepository.save(curtida);
    }

    public Curtida buscarEntidadeAtiva(Long id) {
        return curtidaRepository.findByIdAndAtivoTrue(id)
                .orElseThrow(() -> new NotFoundException("Curtida não encontrada"));
    }

    private CurtidaResponseDTO toResponse(Curtida curtida) {
        return new CurtidaResponseDTO(
                curtida.getId(),
                curtida.getUsuario().getId(),
                curtida.getUsuario().getNome(),
                curtida.getMusica().getId(),
                curtida.getMusica().getTitulo(),
                curtida.getDataCurtida(),
                curtida.isAtivo()
        );
    }
}