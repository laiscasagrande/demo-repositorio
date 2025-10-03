package com.example.demo_repositorio.repositories;

import com.example.demo_repositorio.models.Jogador;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface JogadorRepository extends JpaRepository<Jogador, UUID> { //passo o modelo, que é o Jogador, e o tipo da primary key
} //porta de entrada para fazer todas as operações no banco de dados
