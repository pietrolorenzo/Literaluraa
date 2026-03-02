package br.com.alura.Literalura.DTO;

import com.fasterxml.jackson.annotation.JsonProperty;

public class AuthorDTO {
    @JsonProperty("name")
    private String nome;

    @JsonProperty("birth_year")
    private Integer dataDeNascimento;

    @JsonProperty("death_year")

    private Integer AnoDeMorte;

    public String getName() {
        return nome;
    }

    public Integer getDataDeNascimento() {
        return dataDeNascimento;
    }

    public Integer getAnoDeMorte() {
        return this.AnoDeMorte;
    }

    public AuthorDTO() {}

}