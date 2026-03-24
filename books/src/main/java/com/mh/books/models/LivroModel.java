package com.mh.books.models;

import jakarta.persistence.*;

@Entity

@Table(name = "tb_livro")


public class LivroModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private long id;

    @Column(name = "TituloLivro")
    private String titulo;

    @Column(name = "AutorLivro")
    private String autor;

    @Column(name = "AnoPublicacaoLivro")
    private Integer anoPublicacao;

    public LivroModel() {
    }

    public long getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public Integer getAnoPublicacao() {
        return anoPublicacao;
    }

    public String getAutor() {
        return autor;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public void setAnoPublicacao(Integer anoPublicacao) {
        this.anoPublicacao = anoPublicacao;
    }

}
