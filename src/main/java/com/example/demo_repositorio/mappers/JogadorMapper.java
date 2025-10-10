package com.example.demo_repositorio.mappers;

import com.example.demo_repositorio.dtos.JogadorResponseDTO;
import com.example.demo_repositorio.models.Jogador;

public class JogadorMapper { //vou criar um metodo que responde com um dto
    public JogadorResponseDTO toDto(Jogador jogador){ //recebe um jogador e responde com um objeto do tipo dto
       return new JogadorResponseDTO(
                jogador.getId(),
                jogador.getNome(),
                jogador.getSobrenome()
        );
    }
}
