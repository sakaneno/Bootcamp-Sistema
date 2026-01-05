package org.example;


import lombok.Data;

@Data
public abstract sealed class Conteudo permits Curso,Mentoria{
    protected static final double XP_PADRAO = 10d;
    private String titulo;
    private String descricao;

    public abstract double calcularXp();
}
