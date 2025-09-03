import java.time.LocalDate;

import br.com.dio.desafio.dominio.Bootcamp;
import br.com.dio.desafio.dominio.Curso;
import br.com.dio.desafio.dominio.Dev;
import br.com.dio.desafio.dominio.Mentoria;

public class Main{

    public static void main(String[] args) {

        

        Curso c1= new Curso("Curso Java", "Aprenda Java", 10);
        Curso c2 = new Curso("Curso Python", "Aprenda Python", 7);

        Mentoria m1 = new Mentoria("Mentoria de Auditoria", "O que fazer quando...",LocalDate.now());
        Mentoria m2 = new Mentoria("Mentoria de Kotlin", "Java e Kotlin...",LocalDate.now());

        Bootcamp bootcamp = new Bootcamp();
        Dev d1 = new Dev();
        Dev d2 = new Dev();

        bootcamp.setNome("Bootcamp Java Dev");
        bootcamp.setDescricao("Descrição Java Dev");
        bootcamp.getConteudo().add(c1);
        bootcamp.getConteudo().add(c2);
        bootcamp.getConteudo().add(m1);
        bootcamp.getConteudo().add(m2);
        
        d1.setNome("Kayky");
        d1.inscreverBootcamp(bootcamp);
        System.out.println("Conteudos Inscritos " + d1.getNome() + " " + d1.getConteudosInscritos());
        d1.progredir();
        d1.progredir();
        System.out.println("Conteudos Concluídos " + d1.getNome() + " " + d1.getConteudosConcluidos());
        d2.setNome("Robert ");
        d2.inscreverBootcamp(bootcamp);
        System.out.println("Conteudos Inscritos " + d2.getNome() + " " + d2.getConteudosInscritos());
        d2.progredir();
        System.out.println("Conteudos Concluídos " + d2.getNome() + " " + d2.getConteudosConcluidos());
        
        
    }
}
