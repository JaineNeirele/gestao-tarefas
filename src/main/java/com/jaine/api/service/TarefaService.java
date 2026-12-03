package com.jaine.api.service;

import com.jaine.api.model.Prioridade;
import com.jaine.api.model.Status;
import com.jaine.api.model.Tarefa;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TarefaService {


    //criando array list
    private final List<Tarefa> tarefas = new ArrayList<>();


    //método adicionar (add)
    public void adicionarTarefa(String titulo, Prioridade prioridade, LocalDate dataConclusao) {
        if (titulo == null || titulo.isBlank()) {
            throw new IllegalArgumentException("O título da tarefa não pode ser vazio.");
        }
        Tarefa novaTarefa = new Tarefa(titulo.trim(), prioridade, dataConclusao);
        tarefas.add(novaTarefa);
    }


    //lista de tarefas
    public List<Tarefa> listarTarefas() {
        return Collections.unmodifiableList(tarefas);
    }


    //método de atualizar(set)
    public boolean atualizarLista(String tituloAtual, String novoTitulo, Status novoStatus, Prioridade novaPrioridade, LocalDate novaDataConclusao) {
        if (tituloAtual == null || tituloAtual.isBlank()) {
            return false;
        }


        //percorrendo a lista e ir atualizando o que for necessário
        for (Tarefa tarefa : tarefas) {
            if (tarefa.getTitulo() != null && tarefa.getTitulo().equalsIgnoreCase(tituloAtual.trim())) {
                if (novoTitulo != null && !novoTitulo.isBlank()) {
                    tarefa.setTitulo(novoTitulo.trim());
                }
                if (novaPrioridade != null) {
                    tarefa.setPrioridade(novaPrioridade);
                }
                if (novoStatus == Status.CONCLUIDA) {
                    if (novaDataConclusao == null) {
                        throw new IllegalArgumentException("A data de conclusão é obrigatória quando a tarefa é concluída.");
                    }
                    tarefa.setStatus(Status.CONCLUIDA);
                    tarefa.setDataConclusao(novaDataConclusao);
                } else if (novoStatus != null) {
                    tarefa.setStatus(novoStatus);
                    tarefa.setDataConclusao(null);
                } else if (novaDataConclusao != null) {
                    tarefa.setDataConclusao(novaDataConclusao);
                }
                return true;
            }
        } //final do for
        return false;
    }//final do método atualizar(set)


    //método de deletar(remove)
    public boolean deletarTarefa(String titulo) {
        if (titulo == null || titulo.isBlank()) {
            return false;
        }
        //percorrendo para remover tarefas(em caso de null ou nao/ independente de maiusc. minuscul)
        for (int i = 0; i < tarefas.size(); i++) {
            Tarefa tarefa = tarefas.get(i);
            if (tarefa.getTitulo() != null && tarefa.getTitulo().equalsIgnoreCase(titulo.trim())) {
                tarefas.remove(i);
                return true;
            }
        }//final do for
        return false;
    }//final do metodo


    //metodo validar
    public boolean validarTarefa(String titulo, Status status, Prioridade prioridade, LocalDate dataConclusao) {
        if (titulo == null || titulo.isBlank()) {
            return false;
        }
        if (status == null) {
            return false;
        }
        if (status == Status.CONCLUIDA && dataConclusao == null) {
            return false;
        }
        if (status != Status.CONCLUIDA && dataConclusao != null) {
            return false;
        }
        return true;
    }//final do metodo


    //lista de filtroStatus
    public List<Tarefa> filtrarPorStatus(Status status) {
        if (status == null) {
            throw new IllegalArgumentException("O status para filtro não pode ser nulo.");
        }


        //novo array para guardar essa lista
        List<Tarefa> tarefasFiltradas = new ArrayList<>();


        //percorrer lista
        for (Tarefa tarefa : tarefas) {
            if (tarefa.getStatus() == status) {
                tarefasFiltradas.add(tarefa);
            }
        }
        return Collections.unmodifiableList(tarefasFiltradas);
    }


    //lista filtrarPrioridade
    public List<Tarefa> filtrarPrioridade(Prioridade prioridade) {
        if (prioridade == null) {
            throw new IllegalArgumentException("A prioridade para filtro não pode ser nula.");
        }

        //array
        List<Tarefa> prioridadesFiltradas = new ArrayList<>();

        //percorrer lista
        for (Tarefa tarefa : tarefas) {
            if (tarefa.getPrioridade() == prioridade) {
                prioridadesFiltradas.add(tarefa);
            }
        }

        return Collections.unmodifiableList(prioridadesFiltradas);

    }
}
