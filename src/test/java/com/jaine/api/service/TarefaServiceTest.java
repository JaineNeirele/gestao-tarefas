package com.jaine.api.service;

import com.jaine.api.model.Prioridade;
import com.jaine.api.model.Status;
import com.jaine.api.model.Tarefa;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class TarefaServiceTest {

    private TarefaService service;

    // Roda antes de cada @Test para criar um serviço limpo e isolado
    @BeforeEach
    void setUp() {
        service = new TarefaService();
    }

    // 1. Testa o cadastro de uma tarefa válida
    @Test
    void deveAdicionarTarefaValida() {
        // Agir: adiciona uma tarefa com título, prioridade e data nula
        service.adicionarTarefa("Estudar Java", Prioridade.ALTA, null);

        // Verificar: confere o tamanho da lista e o título cadastrado
        List<Tarefa> tarefas = service.listarTarefas();
        assertEquals(1, tarefas.size());
        assertEquals("Estudar Java", tarefas.get(0).getTitulo());
    }

    // 2. Testa se bloqueia título vazio ou só com espaços
    @Test
    void naoDeveAdicionarTarefaComTituloVazio() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.adicionarTarefa("   ", Prioridade.MEDIA, null);
        });
    }

    // 3. Testa o filtro por status
    @Test
    void deveFiltrarPorStatus() {
        // Preparar: adiciona duas tarefas e conclui a primeira usando atualizarLista
        service.adicionarTarefa("Ler documentação", Prioridade.BAIXA, null);
        service.adicionarTarefa("Fazer exercícios", Prioridade.ALTA, null);
        service.atualizarLista("Ler documentação", null, Status.CONCLUIDA, null, LocalDate.now());

        // Agir: filtra apenas por CONCLUIDA
        List<Tarefa> concluidas = service.filtrarPorStatus(Status.CONCLUIDA);

        // Verificar: deve retornar apenas a tarefa concluída
        assertEquals(1, concluidas.size());
        assertEquals("Ler documentação", concluidas.get(0).getTitulo());
    }

    // 4. Testa se passar status nulo em filtrarPorStatus lança exceção
    @Test
    void naoDeveFiltrarPorStatusNulo() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.filtrarPorStatus(null);
        });
    }

    // 5. Testa o filtro por prioridade
    @Test
    void deveFiltrarPorPrioridade() {
        // Preparar: adiciona tarefas com prioridades diferentes
        service.adicionarTarefa("Revisar código", Prioridade.ALTA, null);
        service.adicionarTarefa("Organizar pastas", Prioridade.BAIXA, null);

        // Agir: filtra apenas por ALTA
        List<Tarefa> altas = service.filtrarPrioridade(Prioridade.ALTA);

        // Verificar: deve retornar apenas a tarefa de prioridade ALTA
        assertEquals(1, altas.size());
        assertEquals("Revisar código", altas.get(0).getTitulo());
    }

    // 6. Testa se passar prioridade nula em filtrarPrioridade lança exceção
    @Test
    void naoDeveFiltrarPorPrioridadeNula() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.filtrarPrioridade(null);
        });
    }

    // 7. Testa atualizarLista: concluir com data e depois reabrir limpando a data
    @Test
    void deveAtualizarListaEDataDeConclusaoCorretamente() {
        // Preparar: cria uma tarefa
        service.adicionarTarefa("Entregar projeto", Prioridade.ALTA, null);
        LocalDate hoje = LocalDate.now();

        // Agir 1: conclui informando a data
        boolean atualizouConclusao = service.atualizarLista(
                "Entregar projeto", null, Status.CONCLUIDA, null, hoje
        );
        Tarefa tarefa = service.listarTarefas().get(0);

        // Verificar 1: retornou true, status CONCLUIDA e data salva
        assertTrue(atualizouConclusao);
        assertEquals(Status.CONCLUIDA, tarefa.getStatus());
        assertEquals(hoje, tarefa.getDataConclusao());

        // Agir 2: muda para EM_ANDAMENTO
        boolean atualizouAndamento = service.atualizarLista(
                "Entregar projeto", null, Status.EM_ANDAMENTO, null, null
        );

        // Verificar 2: retornou true, status EM_ANDAMENTO e data limpa (null)
        assertTrue(atualizouAndamento);
        assertEquals(Status.EM_ANDAMENTO, tarefa.getStatus());
        assertNull(tarefa.getDataConclusao());
    }

    // 8. Testa se concluir tarefa sem data de conclusão lança exceção
    @Test
    void naoDeveConcluirTarefaSemData() {
        service.adicionarTarefa("Testar validação", Prioridade.MEDIA, null);

        assertThrows(IllegalArgumentException.class, () -> {
            service.atualizarLista("Testar validação", null, Status.CONCLUIDA, null, null);
        });
    }

    // 9. Testa deletarTarefa para título existente e inexistente
    @Test
    void deveDeletarTarefaExistenteERetornarFalseParaInexistente() {
        // Preparar: adiciona uma tarefa
        service.adicionarTarefa("Tarefa temporária", Prioridade.BAIXA, null);

        // Agir e Verificar: deletar existente retorna true e deixa a lista vazia
        assertTrue(service.deletarTarefa("Tarefa temporária"));
        assertEquals(0, service.listarTarefas().size());

        // Agir e Verificar: tentar deletar título inexistente retorna false
        assertFalse(service.deletarTarefa("Tarefa que não existe"));
    }
}