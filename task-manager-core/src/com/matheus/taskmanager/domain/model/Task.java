package com.matheus.taskmanager.domain.model;

import com.matheus.taskmanager.domain.enums.TaskStatus;

public class Task {

    String titulo;
    String meta;
    TaskStatus status;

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
    public void concluirTarefa() {
        this.status = TaskStatus.CONCLUIDA;
        System.out.println("Parabéns você concluiu sua tarefa!!");
    }
    public void iniciar() {
        this.status = TaskStatus.EM_ANDAMENTO;
        System.out.println("⏳ A tarefa '" + this.titulo + "' agora está em andamento!\n");
    }
    public String getTitulo() {
        return this.titulo;
    }
}