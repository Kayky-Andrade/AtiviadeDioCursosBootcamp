package br.com.dio.desafio.dominio;

public class Curso extends Conteudo {
   
    protected int cargaHoraria;
    
    public Curso(String titulo, String descricao, int cargaHoraria) {
        this.titulo = titulo;
        this.descricao = descricao;
        this.cargaHoraria = cargaHoraria;
    }

    @Override
    public String toString() {
        return "\nCurso titulo = " + getTitulo() + "\nDescricao = " + getDescricao() + " \nCargaHoraria = " + cargaHoraria + "h\n";
    }

   

    
    
    
    

}
