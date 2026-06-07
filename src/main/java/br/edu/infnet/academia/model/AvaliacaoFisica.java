package br.edu.infnet.academia.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

// Historico medico flexivel guardado no MongoDB
@Document(collection = "avaliacoes_fisicas")
public class AvaliacaoFisica {

    @Id
    private String id;

    private Long alunoId;
    private Double peso;
    private Double altura;
    private Double percentualGordura;
    private String anotacoesMedicas;

    public AvaliacaoFisica() {
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Long getAlunoId() {
        return alunoId;
    }

    public void setAlunoId(Long alunoId) {
        this.alunoId = alunoId;
    }

    public Double getPeso() {
        return peso;
    }

    public void setPeso(Double peso) {
        this.peso = peso;
    }

    public Double getAltura() {
        return altura;
    }

    public void setAltura(Double altura) {
        this.altura = altura;
    }

    public Double getPercentualGordura() {
        return percentualGordura;
    }

    public void setPercentualGordura(Double percentualGordura) {
        this.percentualGordura = percentualGordura;
    }

    public String getAnotacoesMedicas() {
        return anotacoesMedicas;
    }

    public void setAnotacoesMedicas(String anotacoesMedicas) {
        this.anotacoesMedicas = anotacoesMedicas;
    }
}
