package br.insper.minispotify.controller;

import br.insper.minispotify.dto.MusicaRequestDTO;
import br.insper.minispotify.dto.MusicaResponseDTO;
import br.insper.minispotify.service.MusicaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/musicas")
public class MusicaController {

    private final MusicaService musicaService;

    public MusicaController(MusicaService musicaService) {
        this.musicaService = musicaService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public MusicaResponseDTO criar(@RequestBody @Valid MusicaRequestDTO dto) {
        return musicaService.criar(dto);
    }

    @GetMapping
    public List<MusicaResponseDTO> listar() {
        return musicaService.listar();
    }

    @GetMapping("/{id}")
    public MusicaResponseDTO buscarPorId(@PathVariable Long id) {
        return musicaService.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public MusicaResponseDTO atualizar(@PathVariable Long id, @RequestBody @Valid MusicaRequestDTO dto) {
        return musicaService.atualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletar(@PathVariable Long id) {
        musicaService.deletar(id);
    }

    @PostMapping("/{id}/reproduzir")
    public MusicaResponseDTO reproduzir(@PathVariable Long id,
                                        @RequestHeader("X-USER-ID") Long usuarioId) {
        return musicaService.reproduzir(id, usuarioId);
    }
}