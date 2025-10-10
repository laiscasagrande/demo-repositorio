package com.example.demo_repositorio.controllers;

import com.example.demo_repositorio.dtos.JogadorRequestDTO; //com o dto, se fizer uma alteração em jogador, não vai afetar o controller
import com.example.demo_repositorio.models.Jogador; //controller não pode ter acesso às entidades
import com.example.demo_repositorio.dtos.JogadorResponseDTO;
import com.example.demo_repositorio.services.JogadorService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/jogadores")//todas as rotas irão começar com barra jogador
public class JogadorController {
   private JogadorService jogadorService;

   public JogadorController(JogadorService jogadorService){
       this.jogadorService = jogadorService;
   }

    public JogadorResponseDTO createJogador(@RequestBody JogadorRequestDTO jogador) { //indica que é para pegar no corpo
        return jogadorService.createJogador(jogador);
    }

    @GetMapping
    public List<JogadorResponseDTO> getAllJogadores(){
        return jogadorService.getAllJogadores();
    }
}
