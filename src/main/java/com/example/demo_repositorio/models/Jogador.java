package com.example.demo_repositorio.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.util.UUID;

@Entity //indica que isso vai ser uma identidade
public class Jogador {
    @Id //indica que é chave primária
    @GeneratedValue(strategy = GenerationType.UUID)
    UUID id; //mais seguro, não sequencial, alfanumérico, aleatório, leva em consideração o tempo, no qual leva pouquissímo tempo para gerar
    String nome;
    String sobrenome;
    String clube; //para criar os gets e os setters, botão direito e Generate, aí seleciona Geters e Setters

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getSobrenome() {
        return sobrenome;
    }

    public void setSobrenome(String sobrenome) {
        this.sobrenome = sobrenome;
    }

    public String getClube() {
        return clube;
    }

    public void setClube(String clube) {
        this.clube = clube;
    }
}
