package br.insper.minispotify.service;

import br.insper.minispotify.dto.MusicaRequestDTO;
import br.insper.minispotify.dto.MusicaResponseDTO;
import br.insper.minispotify.entity.Album;
import br.insper.minispotify.entity.Artista;
import br.insper.minispotify.entity.Musica;
import br.insper.minispotify.entity.Usuario;
import br.insper.minispotify.exception.BusinessException;
import br.insper.minispotify.exception.NotFoundException;
import br.insper.minispotify.repository.MusicaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MusicaService {

    private final MusicaRepository musicaRepository;
    private final AlbumService albumService;
    private final ArtistaService artistaService;
    private final UsuarioService usuarioService;

    public MusicaService(MusicaRepository musicaRepository,
                         AlbumService albumService,
                         ArtistaService artistaService,
                         UsuarioService usuarioService) {
        this.musicaRepository = musicaRepository;
        this.albumService = albumService;
        this.artistaService = artistaService;
        this.usuarioService = usuarioService;
    }

    public MusicaResponseDTO criar(MusicaRequestDTO dto) {
        Album album = albumService.buscarEntidadeAtiva(dto.albumId());
        Artista artista = artistaService.buscarEntidadeAtiva(dto.artistaId());

        Musica musica = Musica.builder()
                .titulo(dto.titulo())
                .duracaoSegundos(dto.duracaoSegundos())
                .numeroFaixa(dto.numeroFaixa())
                .album(album)
                .artista(artista)
                .totalReproducoes(0L)
                .ativo(true)
                .build();

        return toResponse(musicaRepository.save(musica));
    }

    public List<MusicaResponseDTO> listar() {
        return musicaRepository.findAllByAtivoTrue().stream().map(this::toResponse).toList();
    }

    public MusicaResponseDTO buscarPorId(Long id) {
        return toResponse(buscarEntidadeAtiva(id));
    }

    public MusicaResponseDTO atualizar(Long id, MusicaRequestDTO dto) {
        Musica musica = buscarEntidadeAtiva(id);
        Album album = albumService.buscarEntidadeAtiva(dto.albumId());
        Artista artista = artistaService.buscarEntidadeAtiva(dto.artistaId());

        musica.setTitulo(dto.titulo());
        musica.setDuracaoSegundos(dto.duracaoSegundos());
        musica.setNumeroFaixa(dto.numeroFaixa());
        musica.setAlbum(album);
        musica.setArtista(artista);

        return toResponse(musicaRepository.save(musica));
    }

    public void deletar(Long id) {
        Musica musica = buscarEntidadeAtiva(id);
        musica.setAtivo(false);
        musicaRepository.save(musica);
    }

    public MusicaResponseDTO reproduzir(Long musicaId, Long usuarioId) {
        Usuario usuario = usuarioService.buscarEntidadeAtiva(usuarioId);
        Musica musica = buscarEntidadeAtiva(musicaId);

        if (!usuario.isAtivo()) {
            throw new BusinessException("Usuário inativo não pode reproduzir música");
        }

        musica.setTotalReproducoes(musica.getTotalReproducoes() + 1);
        return toResponse(musicaRepository.save(musica));
    }

    public Musica buscarEntidadeAtiva(Long id) {
        return musicaRepository.findByIdAndAtivoTrue(id)
                .orElseThrow(() -> new NotFoundException("Música não encontrada"));
    }

    private MusicaResponseDTO toResponse(Musica musica) {
        return new MusicaResponseDTO(
                musica.getId(),
                musica.getTitulo(),
                musica.getDuracaoSegundos(),
                musica.getNumeroFaixa(),
                musica.isAtivo(),
                musica.getAlbum().getId(),
                musica.getAlbum().getTitulo(),
                musica.getArtista().getId(),
                musica.getArtista().getNome(),
                musica.getTotalReproducoes()
        );
    }
}