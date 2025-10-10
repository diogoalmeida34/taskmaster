package com.example.taskmaster.service.impl;

import com.example.taskmaster.dto.TaskRequestDTO;
import com.example.taskmaster.dto.TaskResponseDTO;
import com.example.taskmaster.exceptions.ResourceNotFoundException;
import com.example.taskmaster.model.Task;
import com.example.taskmaster.repository.TaskRepository;
import com.example.taskmaster.service.TaskService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class TaskServiceImpl implements TaskService {

    private final TaskRepository repo;

    public TaskServiceImpl(TaskRepository repo) {
        this.repo = repo;
    }

    @Override
    public TaskResponseDTO createTask(TaskRequestDTO dto) {
        validateBusinessRules(dto);
        Task t = new Task(dto.getTitulo(), dto.getDescricao(), dto.getCategoria(), dto.getDataLimite());
        Task saved = repo.save(t);
        return toDto(saved);
    }

    @Override
    public TaskResponseDTO updateTask(Long id, TaskRequestDTO dto) {
        Task existing = repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Task não encontrada com id: " + id));
        validateBusinessRules(dto);
        existing.setTitulo(dto.getTitulo());
        existing.setDescricao(dto.getDescricao());
        existing.setCategoria(dto.getCategoria());
        existing.setDataLimite(dto.getDataLimite());
        Task updated = repo.save(existing);
        return toDto(updated);
    }

    @Override
    public void deleteTask(Long id) {
        Task existing = repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Task não encontrada com id: " + id));
        repo.delete(existing);
    }

    @Override
    public TaskResponseDTO getTaskById(Long id) {
        Task t = repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Task não encontrada com id: " + id));
        return toDto(t);
    }

    @Override
    public Page<TaskResponseDTO> listTasks(String categoria, Pageable pageable) {
        Page<Task> page;
        if (categoria != null && !categoria.isBlank()) {
            page = repo.findByCategoriaIgnoreCase(categoria, pageable);
        } else {
            page = repo.findAll(pageable);
        }
        return page.map(this::toDto);
    }

    private void validateBusinessRules(TaskRequestDTO dto) {
        if (dto.getDataLimite() != null && dto.getDataLimite().isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("dataLimite não pode ser anterior à data atual");
        }
    }

    private TaskResponseDTO toDto(Task t) {
        return new TaskResponseDTO(t.getId(), t.getTitulo(), t.getDescricao(), t.getCategoria(), t.getDataLimite());
    }
}
