package com.example.todolist.service;

import com.example.todolist.dto.TarefaRequestDTO;
import com.example.todolist.dto.TarefaResponseDTO;
import com.example.todolist.model.Tarefa;
import com.example.todolist.repository.TarefaRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class TarefaService {
    private final TarefaRepository repository;

    public TarefaService(TarefaRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public TarefaResponseDTO criar(TarefaRequestDTO dto) {
        Tarefa novaTarefa = new Tarefa(dto.titulo(), dto.descricao());
        Tarefa tarefaSalva = repository.save(novaTarefa);
        return TarefaResponseDTO.deEntidade(tarefaSalva);
    }

    @Transactional(readOnly = true)
    public List<TarefaResponseDTO> listar(Boolean concluida) {
        List<Tarefa> tarefas = (concluida != null)
                ? repository.findByConcluida(concluida)
                : repository.findAll();

        return tarefas.stream()
                .map(TarefaResponseDTO::deEntidade)
                .toList();
    }

    @Transactional(readOnly = true)
    public TarefaResponseDTO buscarPorId(Long id) {
        Tarefa tarefa = buscarEntidadeOuFalhar(id);
        return TarefaResponseDTO.deEntidade(tarefa);
    }

    @Transactional
    public TarefaResponseDTO atualizar(Long id, TarefaRequestDTO dto) {
        Tarefa tarefa = buscarEntidadeOuFalhar(id);
        tarefa.setTitulo(dto.titulo());
        tarefa.setDescricao(dto.descricao());
        return TarefaResponseDTO.deEntidade(tarefa);
    }

    @Transactional
    public TarefaResponseDTO alternarConclusao(Long id) {
        Tarefa tarefa = buscarEntidadeOuFalhar(id);
        tarefa.setConcluida(!tarefa.isConcluida());
        return TarefaResponseDTO.deEntidade(tarefa);
    }

    @Transactional
    public void deletar(Long id) {
        if (!repository.existsById(id)) {
            throw new EntityNotFoundException("Tarefa não encontrada com ID: " + id);
        }
        repository.deleteById(id);
    }

    private Tarefa buscarEntidadeOuFalhar(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Tarefa não encontrada com ID: " + id));
    }
}
