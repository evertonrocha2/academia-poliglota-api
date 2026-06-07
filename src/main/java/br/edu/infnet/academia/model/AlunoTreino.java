package br.edu.infnet.academia.model;

import jakarta.persistence.*;
import java.time.LocalDate;

// Liga aluno e treino guardando dados proprios do vinculo
@Entity
@Table(name = "aluno_treino")
public class AlunoTreino {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "aluno_id")
    private Aluno aluno;

    @ManyToOne
    @JoinColumn(name = "treino_id")
    private Treino treino;

    private LocalDate dataInicio;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusConclusao statusConclusao = StatusConclusao.EM_ANDAMENTO;

    public AlunoTreino() {
    }

    public AlunoTreino(Aluno aluno, Treino treino, LocalDate dataInicio, StatusConclusao statusConclusao) {
        this.aluno = aluno;
        this.treino = treino;
        this.dataInicio = dataInicio;
        this.statusConclusao = statusConclusao;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Aluno getAluno() {
        return aluno;
    }

    public void setAluno(Aluno aluno) {
        this.aluno = aluno;
    }

    public Treino getTreino() {
        return treino;
    }

    public void setTreino(Treino treino) {
        this.treino = treino;
    }

    public LocalDate getDataInicio() {
        return dataInicio;
    }

    public void setDataInicio(LocalDate dataInicio) {
        this.dataInicio = dataInicio;
    }

    public StatusConclusao getStatusConclusao() {
        return statusConclusao;
    }

    public void setStatusConclusao(StatusConclusao statusConclusao) {
        this.statusConclusao = statusConclusao;
    }
}
