package com.github.MarcusDev01.checkpoint.parte2.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public class EmissoraCreateRequest {

    @NotBlank(message = "Nome da emissora é obrigatório")
    private String nome;

    @NotBlank(message = "País é obrigatório")
    private String pais;

    @Positive(message = "Ano de fundação deve ser positivo")
    private int anoFundacao;

    @NotBlank(message = "Canal é obrigatório")
    private String canal;

    private String descricao;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }

    public int getAnoFundacao() {
        return anoFundacao;
    }

    public void setAnoFundacao(int anoFundacao) {
        this.anoFundacao = anoFundacao;
    }

    public String getCanal() {
        return canal;
    }

    public void setCanal(String canal) {
        this.canal = canal;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
}
