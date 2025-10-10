package com.example.taskmaster.controller.test;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.example.taskmaster.model.Task;
import com.example.taskmaster.repository.TaskRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class TaskControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private TaskRepository taskRepository;

    @Autowired
    private ObjectMapper objectMapper;

    private Task task;

    @BeforeEach
    void setUp() {
        taskRepository.deleteAll();

        task = new Task();
        task.setTitulo("Tarefa de Integração");
        task.setDescricao("Testar endpoint POST");
        task.setCategoria("Teste");
        task.setStatus("Pendente");
    }

    @Test
    void deveCriarETrazerTarefaComSucesso() throws Exception {
        // Criação da tarefa
        mockMvc.perform(post("/tasks")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(task)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.titulo", is("Tarefa de Integração")));

        // Verifica se foi salva e pode ser listada
        mockMvc.perform(get("/tasks"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content", hasSize(1)))
                .andExpect(jsonPath("$.content[0].titulo", is("Tarefa de Integração")));
    }
}
