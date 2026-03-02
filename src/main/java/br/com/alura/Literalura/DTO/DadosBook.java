package br.com.alura.Literalura.DTO;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;
import java.util.Objects;

@JsonIgnoreProperties(ignoreUnknown = true)
public class DadosBook {

    @JsonAlias("title")
    private String titulo;

    @JsonAlias("authors")
    private List<Autor> autor;

    @JsonAlias("subjects")
    private List<String> tema;

    @JsonAlias("languages")
    private List<String> linguagem;

    @JsonAlias("download_count")
    private Integer contagemDeDownload;

    public DadosBook() {}

    public String getTitulo() {
        return (titulo == null || titulo.isBlank()) ? "Título Desconhecido" : titulo;
    }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public List<Autor> getAutor() { return autor; }
    public void setAutor(List<Autor> autor) { this.autor = autor; }

    public List<String> getTema() { return tema; }
    public void setTema(List<String> tema) { this.tema = tema; }

    public List<String> getLinguagem() {
        return (linguagem == null || linguagem.isEmpty()) ? List.of("desconhecido") : linguagem;
    }
    public void setLinguagem(List<String> linguagem) { this.linguagem = linguagem; }

    public Integer getContagemDeDownload() { return contagemDeDownload; }
    public void setContagemDeDownload(Integer contagemDeDownload) { this.contagemDeDownload = contagemDeDownload; }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Autor extends AuthorDTO {
        @JsonAlias("name")
        private String name;

        public String getName() {
            return (name == null || name.isBlank()) ? "Autor Desconhecido" : name;
        }
        public void setName(String name) { this.name = name; }
    }
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof DadosBook)) return false;
        DadosBook book = (DadosBook) o;
        return Objects.equals(titulo, book.titulo) &&
                Objects.equals(autor, book.autor) &&
                Objects.equals(tema, book.tema) &&
                Objects.equals(linguagem, book.linguagem) &&
                Objects.equals(contagemDeDownload, book.contagemDeDownload);
    }

    @Override
    public int hashCode() {
        return Objects.hash(titulo, autor, tema, linguagem, contagemDeDownload);
    }
}