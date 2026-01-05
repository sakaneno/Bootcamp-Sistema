package org.example;

import lombok.Data;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Optional;
import java.util.Set;

@Data
public class Dev {
    private String nomeDev;
    //Já que eu não posso repetir um determinado Conetudo então vamos usar o Set
    private Set<Conteudo> conteudosIscritos = new LinkedHashSet<>();
    private LinkedHashSet<Conteudo> conteudosConcluidos = new LinkedHashSet();


    public void inscreverBootcap(Bootcamp bootcamp){
        this.conteudosIscritos.addAll(bootcamp.getConteuds());
        bootcamp.getDevs().add(this);
    }
    public void progredir(){
        Optional<Conteudo> conteudo = this.conteudosIscritos.stream().findFirst();
        if(conteudo.isPresent()){
            this.conteudosConcluidos.add(conteudo.get());
            this.conteudosIscritos.remove(conteudo.get());
        }
        else {
            System.err.println("Vc não está matriculado em nenhum Curso.");
        }
    }
    public double clacularTotalXp(){
        return this.conteudosConcluidos
                .stream()
                .mapToDouble(Conteudo -> Conteudo.calcularXp())
                .sum();
    }

}
