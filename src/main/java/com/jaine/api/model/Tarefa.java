package com.jaine.api.model;

import java.time.LocalDate;

public class Tarefa {

    private String titulo;
    private Status status;
    private Prioridade prioridade;
    private LocalDate dataConclusao;

    public Tarefa(String titulo, Prioridade prioridade, LocalDate dataConclusao) {
        this.titulo = titulo;
        this.status = Status.PENDENTE;
        this.prioridade = prioridade;
        this.dataConclusao = dataConclusao;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public Prioridade getPrioridade() {
        return prioridade;
    }

    public void setPrioridade(Prioridade prioridade) {
        this.prioridade = prioridade;
    }

    public LocalDate getDataConclusao() {
        return dataConclusao;
    }

    public void setDataConclusao(LocalDate dataConclusao) {
        this.dataConclusao = dataConclusao;
    }

    @Override
    public String toString() {
        return "Tarefa{" +
                "titulo='" + titulo + '\'' +
                ", prioridade=" + prioridade +
                ", status=" + status +
                ", dataConclusao=" + dataConclusao +
                '}';
    }
}