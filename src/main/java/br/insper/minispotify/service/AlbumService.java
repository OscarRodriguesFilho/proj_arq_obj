package br.insper.minispotify.service;

import br.insper.minispotify.dto.AlbumRequestDTO;
import br.insper.minispotify.dto.AlbumResponseDTO;
import br.insper.minispotify.entity.Album;
import br.insper.minispotify.entity.Artista;
import br.insper.minispotify.exception.NotFoundException;
import br.insper.minispotify.repository.AlbumRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AlbumService {

    private final AlbumRepository albumRepository;
    private final ArtistaService artistaService;

    public AlbumService(AlbumRepository albumRepository, ArtistaService artistaService) {
        this.albumRepository = albumRepository;
        this.artistaService = artistaService;
    }

    public AlbumResponseDTO criar(AlbumRequestDTO dto) {
        Artista artista = artistaService.buscarEntidadeAtiva(dto.artistaId());

        Album album = Album.builder()
                .titulo(dto.titulo())
                .dataLancamento(dto.dataLancamento())
                .artista(artista)
                .ativo(true)
                .build();

        return toResponse(albumRepository.save(album));
    }

    public List<AlbumResponseDTO> listar() {
        return albumRepository.findAllByAtivoTrue().stream().map(this::toResponse).toList();
    }

    public AlbumResponseDTO buscarPorId(Long id) {
        return toResponse(buscarEntidadeAtiva(id));
    }

    public AlbumResponseDTO atualizar(Long id, AlbumRequestDTO dto) {
        Album album = buscarEntidadeAtiva(id);
        Artista artista = artistaService.buscarEntidadeAtiva(dto.artistaId());

        album.setTitulo(dto.titulo());
        album.setDataLancamento(dto.dataLancamento());
        album.setArtista(artista);

        return toResponse(albumRepository.save(album));
    }

    public void deletar(Long id) {
        Album album = buscarEntidadeAtiva(id);
        album.setAtivo(false);
        albumRepository.save(album);
    }

    public Album buscarEntidadeAtiva(Long id) {
        return albumRepository.findByIdAndAtivoTrue(id)
                .orElseThrow(() -> new NotFoundException("Álbum não encontrado"));
    }

    private AlbumResponseDTO toResponse(Album album) {
        return new AlbumResponseDTO(
                album.getId(),
                album.getTitulo(),
                album.getDataLancamento(),
                album.isAtivo(),
                album.getArtista().getId(),
                album.getArtista().getNome()
        );
    }
}