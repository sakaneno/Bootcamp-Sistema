package org.example;

import lombok.Data;

@Data
public non-sealed class Curso extends Conteudo{
    //Curso herda com a Class Conteudo
    private int cargaHoraria;


    @Override
    public double calcularXp() {
        //Criamos a nossa regra de negócio
        return XP_PADRAO * this.getCargaHoraria();
    }

    @Override
    public String toString() {
        return "++++++++++ Curso +++++++++++++\n Titulo: " + this.getTitulo() +
                "\nDescricao: " + this.getDescricao() +
                "\nCarga Horária: " + this.getCargaHoraria();
    }
}
