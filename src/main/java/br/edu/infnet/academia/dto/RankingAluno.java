package br.edu.infnet.academia.dto;

// Projecao usada na consulta de ranking
public interface RankingAluno {
    Long getAlunoId();
    String getNome();
    Long getTotalConclusoes();
}
