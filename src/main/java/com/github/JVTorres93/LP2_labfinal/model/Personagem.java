package com.github.jvtorres93.lp2labfinal.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data // Gera Getters, Setters, toString, hashCode, equals
@NoArgsConstructor // Gera um construtor sem argumentos
@AllArgsConstructor // Gera um construtor com todos os argumentos
public class Personagem {

    private Long id;
    private String nome;
    private Integer nivel;
    private Double creditos;

}