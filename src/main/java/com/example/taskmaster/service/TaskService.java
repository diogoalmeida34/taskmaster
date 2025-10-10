package com.example.taskmaster.service;

import com.example.taskmaster.dto.TaskRequestDTO;
import com.example.taskmaster.dto.TaskResponseDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface TaskService {
    TaskResponseDTO createTask(TaskRequestDTO dto);
    TaskResponseDTO updateTask(Long id, TaskRequestDTO dto);
    void deleteTask(Long id);
    TaskResponseDTO getTaskById(Long id);
    Page<TaskResponseDTO> listTasks(String categoria, Pageable pageable);
}
