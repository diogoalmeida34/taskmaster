package com.example.taskmaster.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;

public class TaskRequestDTO {
    @NotBlank(message = "titulo é obrigatório")
    @Size(max = 255)
    private String titulo;

    private String descricao;

    @NotBlank(message = "categoria é obrigatória")
    private String categoria;

    private LocalDate dataLimite;

    public TaskRequestDTO() {}

    // getters / setters
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    public LocalDate getDataLimite() { return dataLimite; }
    public void setDataLimite(LocalDate dataLimite) { this.dataLimite = dataLimite; }
}
