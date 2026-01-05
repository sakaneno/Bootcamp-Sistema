package org.example;

import lombok.Data;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

@Data
public class Bootcamp {
    private String nome;
    private String descricao;
    private final LocalDate dataInicio = LocalDate.now();
    private final LocalDate dataFinal = LocalDate.now().plusDays(45);

    //Hashet porque a ordem de entrada é irrelevante para mim!
    private Set<Dev> devs = new HashSet<>();
    //Aqui a gente usa o LinkedH porque a ordem de entrada importa
    private Set<Conteudo> conteuds = new LinkedHashSet<>();

}
