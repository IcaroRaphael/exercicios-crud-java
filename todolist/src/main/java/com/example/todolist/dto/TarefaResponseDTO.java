package com.example.todolist.dto;

import com.example.todolist.model.Tarefa;

import java.time.LocalDateTime;

public record TarefaResponseDTO(
        Long id,
        String titulo,
        String descricao,
        boolean concluida,
        LocalDateTime criadaEm
) {
    public static TarefaResponseDTO deEntidade(Tarefa tarefa) {
        return new TarefaResponseDTO(
                tarefa.getId(),
                tarefa.getTitulo(),
                tarefa.getDescricao(),
                tarefa.isConcluida(),
                tarefa.getCriadaEm()
        );
    }
}
