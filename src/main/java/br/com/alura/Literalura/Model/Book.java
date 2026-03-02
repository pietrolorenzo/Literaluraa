package br.com.alura.Literalura.Model;

import jakarta.persistence.*;

@Entity
@Table(name = "books")
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String titulo;
    private String tema;
    private String linguagem;
    private Integer contagemDeDownloads;

    @ManyToOne
    @JoinColumn(name = "autor_id") // coluna de referência para o Author
    private Author autor;

    public Book() {}

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getTema() {
        return tema;
    }

    public void setTema(String tema) {
        this.tema = tema;
    }

    public String getLinguagem() {
        return linguagem;
    }

    public void setLinguagem(String linguagem) {
        this.linguagem = linguagem;
    }

    public Integer getContagemDeDownloads() {
        return contagemDeDownloads;
    }

    public void setContagemDeDownloads(Integer contagemDeDownloads) {
        this.contagemDeDownloads = contagemDeDownloads;
    }

    public Author getAutor() {
        return autor;
    }

    public void setAutor(Author autor) {
        this.autor = autor;
    }
}
