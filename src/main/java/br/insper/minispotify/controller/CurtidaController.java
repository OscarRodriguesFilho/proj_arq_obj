package br.insper.minispotify.controller;

import br.insper.minispotify.dto.CurtidaRequestDTO;
import br.insper.minispotify.dto.CurtidaResponseDTO;
import br.insper.minispotify.service.CurtidaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/curtidas")
public class CurtidaController {

    private final CurtidaService curtidaService;

    public CurtidaController(CurtidaService curtidaService) {
        this.curtidaService = curtidaService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CurtidaResponseDTO criar(@RequestBody @Valid CurtidaRequestDTO dto) {
        return curtidaService.criar(dto);
    }

    @GetMapping
    public List<CurtidaResponseDTO> listar() {
        return curtidaService.listar();
    }

    @GetMapping("/{id}")
    public CurtidaResponseDTO buscarPorId(@PathVariable Long id) {
        return curtidaService.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public CurtidaResponseDTO atualizar(@PathVariable Long id, @RequestBody @Valid CurtidaRequestDTO dto) {
        return curtidaService.atualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletar(@PathVariable Long id) {
        curtidaService.deletar(id);
    }
}