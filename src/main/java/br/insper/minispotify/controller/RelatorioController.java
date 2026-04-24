package br.insper.minispotify.controller;

import br.insper.minispotify.dto.TopMusicaResponseDTO;
import br.insper.minispotify.service.RelatorioService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@RestController
@RequestMapping("/relatorios")
public class RelatorioController {

    private final RelatorioService relatorioService;

    public RelatorioController(RelatorioService relatorioService) {
        this.relatorioService = relatorioService;
    }

    @GetMapping("/top-musicas")
    public List<TopMusicaResponseDTO> topMusicas() {
        return relatorioService.top10MusicasMaisReproduzidas();
    }
}