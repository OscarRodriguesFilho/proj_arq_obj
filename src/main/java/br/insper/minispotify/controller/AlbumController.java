package br.insper.minispotify.controller;

import br.insper.minispotify.dto.AlbumRequestDTO;
import br.insper.minispotify.dto.AlbumResponseDTO;
import br.insper.minispotify.service.AlbumService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/albuns")
public class AlbumController {

    private final AlbumService albumService;

    public AlbumController(AlbumService albumService) {
        this.albumService = albumService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AlbumResponseDTO criar(@RequestBody @Valid AlbumRequestDTO dto) {
        return albumService.criar(dto);
    }

    @GetMapping
    public List<AlbumResponseDTO> listar() {
        return albumService.listar();
    }

    @GetMapping("/{id}")
    public AlbumResponseDTO buscarPorId(@PathVariable Long id) {
        return albumService.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public AlbumResponseDTO atualizar(@PathVariable Long id, @RequestBody @Valid AlbumRequestDTO dto) {
        return albumService.atualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletar(@PathVariable Long id) {
        albumService.deletar(id);
    }
}