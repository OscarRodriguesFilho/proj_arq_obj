package br.insper.minispotify.service;

import br.insper.minispotify.dto.TopMusicaResponseDTO;
import br.insper.minispotify.repository.MusicaRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RelatorioService {

    private final MusicaRepository musicaRepository;

    public RelatorioService(MusicaRepository musicaRepository) {
        this.musicaRepository = musicaRepository;
    }

    public List<TopMusicaResponseDTO> top10MusicasMaisReproduzidas() {
        return musicaRepository.buscarTopMusicas(PageRequest.of(0, 10));
    }
}