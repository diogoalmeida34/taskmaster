package com.example.taskmaster.controller;

import com.example.taskmaster.dto.TaskRequestDTO;
import com.example.taskmaster.dto.TaskResponseDTO;
import com.example.taskmaster.service.TaskService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    private final TaskService service;

    public TaskController(TaskService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<TaskResponseDTO> createTask(@Validated @RequestBody TaskRequestDTO dto) {
        TaskResponseDTO created = service.createTask(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TaskResponseDTO> updateTask(@PathVariable Long id, @Validated @RequestBody TaskRequestDTO dto) {
        TaskResponseDTO updated = service.updateTask(id, dto);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long id) {
        service.deleteTask(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<TaskResponseDTO> getById(@PathVariable Long id) {
        TaskResponseDTO dto = service.getTaskById(id);
        return ResponseEntity.ok(dto);
    }

    /**
     * Listar com paginação, ordenação e filtro por categoria.
     * Exemplos:
     * GET /tasks?page=0&size=10&sort=dataLimite,asc
     * GET /tasks?categoria=Trabalho&page=0&size=5&sort=titulo,desc
     * Observação: a forma de passar sort pode ser adaptada para múltiplos critérios; aqui foi usado
     * um formato simples ?sort=campo,asc.
     */
    @GetMapping
    public ResponseEntity<Page<TaskResponseDTO>> listTasks(
            @RequestParam(required = false) String categoria,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id,asc") String[] sort
    ) {
        // parse sort param: e.g. sort=dataLimite,asc
        String sortBy = "id";
        Sort.Direction direction = Sort.Direction.ASC;
        if (sort.length > 0 && sort[0] != null) {
            String[] parts = sort[0].split(",");
            if (parts.length > 0 && !parts[0].isBlank()) sortBy = parts[0];
            if (parts.length > 1) direction = "desc".equalsIgnoreCase(parts[1]) ? Sort.Direction.DESC : Sort.Direction.ASC;
        }
        Pageable pageable = PageRequest.of(page, size, Sort.by(direction, sortBy));
        Page<TaskResponseDTO> result = service.listTasks(categoria, pageable);
        return ResponseEntity.ok(result);
    }
}
