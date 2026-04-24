package br.insper.minispotify.service;

import br.insper.minispotify.dto.MusicaResumoDTO;
import br.insper.minispotify.dto.PlaylistRequestDTO;
import br.insper.minispotify.dto.PlaylistResponseDTO;
import br.insper.minispotify.entity.Musica;
import br.insper.minispotify.entity.Playlist;
import br.insper.minispotify.entity.Usuario;
import br.insper.minispotify.exception.BusinessException;
import br.insper.minispotify.exception.NotFoundException;
import br.insper.minispotify.exception.UnauthorizedException;
import br.insper.minispotify.repository.PlaylistRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class PlaylistService {

    private final PlaylistRepository playlistRepository;
    private final UsuarioService usuarioService;
    private final MusicaService musicaService;

    public PlaylistService(PlaylistRepository playlistRepository,
                           UsuarioService usuarioService,
                           MusicaService musicaService) {
        this.playlistRepository = playlistRepository;
        this.usuarioService = usuarioService;
        this.musicaService = musicaService;
    }

    public PlaylistResponseDTO criar(PlaylistRequestDTO dto) {
        Usuario usuario = usuarioService.buscarEntidadeAtiva(dto.usuarioId());

        if (!usuario.isAtivo()) {
            throw new BusinessException("Usuário inativo não pode criar playlist");
        }

        Playlist playlist = Playlist.builder()
                .nome(dto.nome())
                .publica(dto.publica())
                .dataCriacao(LocalDateTime.now())
                .usuario(usuario)
                .ativo(true)
                .build();

        return toResponse(playlistRepository.save(playlist));
    }

    public List<PlaylistResponseDTO> listar() {
        return playlistRepository.findAllByAtivoTrue().stream().map(this::toResponse).toList();
    }

    public PlaylistResponseDTO buscarPorId(Long id) {
        return toResponse(buscarEntidadeAtiva(id));
    }

    public PlaylistResponseDTO atualizar(Long id, PlaylistRequestDTO dto) {
        Playlist playlist = buscarEntidadeAtiva(id);
        Usuario usuario = usuarioService.buscarEntidadeAtiva(dto.usuarioId());

        if (!playlist.getUsuario().getId().equals(usuario.getId())) {
            throw new UnauthorizedException("A playlist só pode permanecer com o dono original");
        }

        playlist.setNome(dto.nome());
        playlist.setPublica(dto.publica());

        return toResponse(playlistRepository.save(playlist));
    }

    public void deletar(Long id) {
        Playlist playlist = buscarEntidadeAtiva(id);
        playlist.setAtivo(false);
        playlistRepository.save(playlist);
    }

    public PlaylistResponseDTO adicionarMusica(Long playlistId, Long musicaId, Long usuarioId) {
        Playlist playlist = buscarEntidadeAtiva(playlistId);
        Musica musica = musicaService.buscarEntidadeAtiva(musicaId);

        if (!playlist.getUsuario().getId().equals(usuarioId)) {
            throw new UnauthorizedException("Apenas o dono da playlist pode adicionar músicas");
        }

        if (playlist.getMusicas().stream().anyMatch(m -> m.getId().equals(musicaId))) {
            throw new BusinessException("Essa música já está na playlist");
        }

        playlist.getMusicas().add(musica);
        return toResponse(playlistRepository.save(playlist));
    }

    public Playlist buscarEntidadeAtiva(Long id) {
        return playlistRepository.findByIdAndAtivoTrue(id)
                .orElseThrow(() -> new NotFoundException("Playlist não encontrada"));
    }

    private PlaylistResponseDTO toResponse(Playlist playlist) {
        List<MusicaResumoDTO> musicas = playlist.getMusicas().stream()
                .map(m -> new MusicaResumoDTO(m.getId(), m.getTitulo()))
                .toList();

        return new PlaylistResponseDTO(
                playlist.getId(),
                playlist.getNome(),
                playlist.isPublica(),
                playlist.isAtivo(),
                playlist.getDataCriacao(),
                playlist.getUsuario().getId(),
                playlist.getUsuario().getNome(),
                musicas
        );
    }
}