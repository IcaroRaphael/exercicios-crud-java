package com.example.todolist.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "tarefas")
public class Tarefa {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String titulo;

    @Column(length = 100)
    private String descricao;

    @Column(nullable = false)
    private boolean concluida = false;

    @Column(nullable = false, updatable = false)
    private LocalDateTime criadaEm;

    public Tarefa() {
    }

    public Tarefa(String descricao, String titulo) {
        this.descricao = descricao;
        this.titulo = titulo;
    }

    @PrePersist
    protected void aoCriar() {
        this.criadaEm = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public boolean isConcluida() {
        return concluida;
    }

    public void setConcluida(boolean concluida) {
        this.concluida = concluida;
    }

    public LocalDateTime getCriadaEm() {
        return criadaEm;
    }
}
