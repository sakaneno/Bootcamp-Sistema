package org.example;

import lombok.Data;

import java.time.LocalDate;

@Data
public non-sealed class Mentoria extends Conteudo{
    private LocalDate dataMentoria;
    @Override
    public double calcularXp() {
        return XP_PADRAO + 20d;
    }
    //Falta uma variável

    @Override
    public String toString(){
        return "Título: "+this.getTitulo()+
                "\nDescrição: "+this.getDescricao()+
                "\nData da Mentoria: "+this.getDataMentoria();
    }

}
