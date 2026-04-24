package br.insper.minispotify.controller;

import br.insper.minispotify.dto.PlaylistRequestDTO;
import br.insper.minispotify.dto.PlaylistResponseDTO;
import br.insper.minispotify.service.PlaylistService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/playlists")
public class PlaylistController {

    private final PlaylistService playlistService;

    public PlaylistController(PlaylistService playlistService) {
        this.playlistService = playlistService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PlaylistResponseDTO criar(@RequestBody @Valid PlaylistRequestDTO dto) {
        return playlistService.criar(dto);
    }

    @GetMapping
    public List<PlaylistResponseDTO> listar() {
        return playlistService.listar();
    }

    @GetMapping("/{id}")
    public PlaylistResponseDTO buscarPorId(@PathVariable Long id) {
        return playlistService.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public PlaylistResponseDTO atualizar(@PathVariable Long id, @RequestBody @Valid PlaylistRequestDTO dto) {
        return playlistService.atualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletar(@PathVariable Long id) {
        playlistService.deletar(id);
    }

    @PostMapping("/{playlistId}/musicas/{musicaId}")
    public PlaylistResponseDTO adicionarMusica(@PathVariable Long playlistId,
                                               @PathVariable Long musicaId,
                                               @RequestHeader("X-USER-ID") Long usuarioId) {
        return playlistService.adicionarMusica(playlistId, musicaId, usuarioId);
    }
}