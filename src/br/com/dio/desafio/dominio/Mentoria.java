package br.com.dio.desafio.dominio;

import java.time.LocalDate;

public class Mentoria extends Conteudo{
    
    protected LocalDate data;

    public Mentoria(String titulo, String descricao,LocalDate data) {
        this.titulo = titulo;
        this.descricao = descricao;
        this.data = data;
    }

    @Override
    public String toString() {
        return "\nMentoria titulo = " + getTitulo() + "\nDescricao = " + getDescricao() + "\nData = " + data + "\n";
    }

    

    
    
    


}
