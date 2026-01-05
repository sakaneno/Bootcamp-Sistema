package org.example;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Mentoria ment = new Mentoria();
        ment.setTitulo("Nova Jornada Dev");
        ment.setDescricao("Sejam todos bem - vindos!");
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/mm/YYYY");
        ment.setDataMentoria(LocalDate.now());
        System.out.println(ment.toString());


        // POLIMORFISMO puro rapaz!
        System.out.println("=======================");
        Conteudo curso1 = new Curso();
        curso1.setTitulo("Eu sou curso um!");
        curso1.setDescricao("A inicialização só reconhece comportamentos do Pai.");
        System.out.println(curso1.toString());
        System.out.println("========================");

        Curso curso = new Curso();
        curso.setTitulo("Matemática");
        curso.setDescricao("Venha aprender Matemática rapaz!");
        curso.setCargaHoraria(120);

        //System.out.println(curso.toString());

        Bootcamp bc = new Bootcamp();
        System.out.println(bc.hashCode());






        //Ordem de execução
        Bootcamp butcamp = new Bootcamp();
        butcamp.setNome("Bootcamp Desenvolvimento Java");
        butcamp.setDescricao("Trazr aqui toda a descrição necessária do Bootcap.");
        butcamp.getConteuds().add(curso);
        butcamp.getConteuds().add(curso1);
        butcamp.getConteuds().add(ment);

        Dev devSaka = new Dev();
        devSaka.setNomeDev("Sakaneno Paulo");
        devSaka.inscreverBootcap(butcamp);
        System.out.println("Conteúdo Inscrito: " +devSaka.getConteudosIscritos());
        devSaka.progredir();
        System.out.println("Conteúdo Concluídos " +devSaka.getConteudosConcluidos());
        System.out.println("Carga Total: " +devSaka.clacularTotalXp());



        Dev devJoao = new Dev();
        devJoao.setNomeDev("João Pembele");
    }
}