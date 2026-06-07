package br.edu.infnet.academia.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "instrutor")
public class Instrutor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    // Registro do conselho de educacao fisica
    @Column(nullable = false)
    private String cref;

    // Um instrutor gerencia varios treinos
    @JsonIgnore
    @OneToMany(mappedBy = "instrutor")
    private List<Treino> treinos = new ArrayList<>();

    public Instrutor() {
    }

    public Instrutor(String nome, String cref) {
        this.nome = nome;
        this.cref = cref;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCref() {
        return cref;
    }

    public void setCref(String cref) {
        this.cref = cref;
    }

    public List<Treino> getTreinos() {
        return treinos;
    }

    public void setTreinos(List<Treino> treinos) {
        this.treinos = treinos;
    }
}
