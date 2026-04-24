package br.insper.minispotify.controller;

import br.insper.minispotify.dto.ArtistaRequestDTO;
import br.insper.minispotify.dto.ArtistaResponseDTO;
import br.insper.minispotify.service.ArtistaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/artistas")
public class ArtistaController {

    private final ArtistaService artistaService;

    public ArtistaController(ArtistaService artistaService) {
        this.artistaService = artistaService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ArtistaResponseDTO criar(@RequestBody @Valid ArtistaRequestDTO dto) {
        return artistaService.criar(dto);
    }

    @GetMapping
    public List<ArtistaResponseDTO> listar() {
        return artistaService.listar();
    }

    @GetMapping("/{id}")
    public ArtistaResponseDTO buscarPorId(@PathVariable Long id) {
        return artistaService.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public ArtistaResponseDTO atualizar(@PathVariable Long id, @RequestBody @Valid ArtistaRequestDTO dto) {
        return artistaService.atualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletar(@PathVariable Long id) {
        artistaService.deletar(id);
    }
}