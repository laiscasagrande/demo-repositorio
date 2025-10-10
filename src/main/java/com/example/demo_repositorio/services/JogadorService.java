package com.example.demo_repositorio.services;

import com.example.demo_repositorio.dtos.JogadorRequestDTO;
import com.example.demo_repositorio.dtos.JogadorResponseDTO;
import com.example.demo_repositorio.mappers.JogadorMapper;
import com.example.demo_repositorio.models.Jogador;
import com.example.demo_repositorio.repositories.JogadorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service //indica para o spring que é um componente do tipo Service
public class JogadorService {
    private JogadorRepository jogadorRepository;
    private JogadorMapper jogadorMapper;

    public JogadorService(
            JogadorRepository jogadorRepository,
            JogadorMapper jogadorMapper
    ) {
        this.jogadorRepository = jogadorRepository;
        this.jogadorMapper = jogadorMapper;
    }

    public JogadorResponseDTO createJogador(JogadorRequestDTO jogadorRequestDTO) {
        Jogador novoJogador = new Jogador();
        novoJogador.setNome(jogadorRequestDTO.nome());
        novoJogador.setSobrenome(jogadorRequestDTO.sobrenome());
        novoJogador.setClube("Criciúma");
        jogadorRepository.save(novoJogador);
        return jogadorMapper.toDto(novoJogador);
    }

    public List<JogadorResponseDTO> getAllJogadores() {
        return jogadorRepository.findAll().stream().map(jogadorMapper::toDto).toList();
    }
}
