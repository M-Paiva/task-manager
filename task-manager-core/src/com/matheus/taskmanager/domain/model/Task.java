package com.matheus.taskmanager.domain.model;

import com.matheus.taskmanager.domain.enums.TaskStatus;

public class Task {

    private String titulo;
    private String meta;
    private TaskStatus status;

    public Task(String titulo, String meta) {
        this.titulo = titulo;
        this.meta = meta;
        this.status = TaskStatus.INCOMPLETA;
    }

    public void exibirTarefa() {
        System.out.println("Titulo: " + this.titulo);
        System.out.println("Meta: " + this.meta);
        System.out.println("Status: " + this.status);
        System.out.println("--------------------------");
    }
    public String getTitulo() {
        return this.titulo;
    }

    public TaskStatus getStatus(){
        return this.status;
    }
    public void setStatus(TaskStatus novoStatus) {
        this.status = novoStatus;
    }
}