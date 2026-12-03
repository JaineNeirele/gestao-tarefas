package com.jaine.api.app;

import com.jaine.api.model.Prioridade;
import com.jaine.api.model.Status;
import com.jaine.api.service.TarefaService;
import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        TarefaService service = new TarefaService();

        System.out.print("Título da tarefa: ");
        String titulo = scanner.nextLine().trim();

        System.out.print("Prioridade (ALTA, MEDIA, BAIXA): ");
        Prioridade prioridade = Prioridade.valueOf(scanner.nextLine().trim().toUpperCase());

        System.out.print("Status (PENDENTE, EM_ANDAMENTO, CONCLUIDA): ");
        Status status = Status.valueOf(scanner.nextLine().trim().toUpperCase());

        System.out.print("Data de conclusão (AAAA-MM-DD) ou enter para vazio: ");
        String dataTexto = scanner.nextLine().trim();
        LocalDate dataConclusao = dataTexto.isBlank() ? null : LocalDate.parse(dataTexto);

        service.adicionarTarefa(titulo, prioridade, dataConclusao);

        System.out.println("Tarefas cadastradas: " + service.listarTarefas());

        scanner.close();
    }
}