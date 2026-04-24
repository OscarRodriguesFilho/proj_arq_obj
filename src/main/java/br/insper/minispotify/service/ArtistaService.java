package br.insper.minispotify.service;

import br.insper.minispotify.dto.ArtistaRequestDTO;
import br.insper.minispotify.dto.ArtistaResponseDTO;
import br.insper.minispotify.entity.Artista;
import br.insper.minispotify.exception.NotFoundException;
import br.insper.minispotify.repository.ArtistaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ArtistaService {

    private final ArtistaRepository artistaRepository;

    public ArtistaService(ArtistaRepository artistaRepository) {
        this.artistaRepository = artistaRepository;
    }

    public ArtistaResponseDTO criar(ArtistaRequestDTO dto) {
        Artista artista = Artista.builder()
                .nome(dto.nome())
                .generoMusical(dto.generoMusical())
                .paisOrigem(dto.paisOrigem())
                .ativo(true)
                .build();

        return toResponse(artistaRepository.save(artista));
    }

    public List<ArtistaResponseDTO> listar() {
        return artistaRepository.findAllByAtivoTrue().stream().map(this::toResponse).toList();
    }

    public ArtistaResponseDTO buscarPorId(Long id) {
        return toResponse(buscarEntidadeAtiva(id));
    }

    public ArtistaResponseDTO atualizar(Long id, ArtistaRequestDTO dto) {
        Artista artista = buscarEntidadeAtiva(id);

        artista.setNome(dto.nome());
        artista.setGeneroMusical(dto.generoMusical());
        artista.setPaisOrigem(dto.paisOrigem());

        return toResponse(artistaRepository.save(artista));
    }

    public void deletar(Long id) {
        Artista artista = buscarEntidadeAtiva(id);
        artista.setAtivo(false);
        artistaRepository.save(artista);
    }

    public Artista buscarEntidadeAtiva(Long id) {
        return artistaRepository.findByIdAndAtivoTrue(id)
                .orElseThrow(() -> new NotFoundException("Artista não encontrado"));
    }

    private ArtistaResponseDTO toResponse(Artista artista) {
        return new ArtistaResponseDTO(
                artista.getId(),
                artista.getNome(),
                artista.getGeneroMusical(),
                artista.getPaisOrigem(),
                artista.isAtivo()
        );
    }
}