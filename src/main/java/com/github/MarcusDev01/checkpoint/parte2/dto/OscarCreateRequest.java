package com.github.MarcusDev01.checkpoint.parte2.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public class OscarCreateRequest {

    @NotBlank(message = "Nome do filme é obrigatório")
    private String filme;

    @NotBlank(message = "Categoria é obrigatória")
    private String categoria;

    @Positive(message = "Ano deve ser positivo")
    private int ano;

    @NotBlank(message = "Diretor é obrigatório")
    private String diretor;

    private String descricao;

    public String getFilme() {
        return filme;
    }

    public void setFilme(String filme) {
        this.filme = filme;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public int getAno() {
        return ano;
    }

    public void setAno(int ano) {
        this.ano = ano;
    }

    public String getDiretor() {
        return diretor;
    }

    public void setDiretor(String diretor) {
        this.diretor = diretor;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
}
