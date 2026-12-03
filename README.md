# gestao-tarefas

Aplicação de gestão de tarefas em Java desenvolvida com Maven e testes unitários com **JUnit 5**.

## Estrutura do projeto

- `src/main/java/com/jaine/api/app/Main.java` — ponto de entrada da aplicação na consola.
- `src/main/java/com/jaine/api/model/` — classes de modelo (`Tarefa`, `Prioridade`, `Status`).
- `src/main/java/com/jaine/api/service/TarefaService.java` — regras de negócio, filtros, validação, atualização e remoção de tarefas.
- `src/test/java/com/jaine/api/service/TarefaServiceTest.java` — bateria de testes unitários com JUnit 5.

## Funcionalidades e regras principais

- **Adicionar tarefa:** exige título não vazio e inicia a tarefa com o estado `PENDENTE`.
- **Listar e filtrar:** permite consultar todas as tarefas ou filtrar por `Status` e `Prioridade` (lançando exceção quando o filtro é nulo).
- **Atualizar tarefa (`atualizarLista`):** atualiza título, prioridade, estado e data de conclusão; exige data ao marcar como `CONCLUIDA` e limpa a data quando volta a outro estado.
- **Remover tarefa (`deletarTarefa`):** remove uma tarefa pelo título (ignorando maiúsculas/minúsculas e espaços nas extremidades).

## Como executar os testes

Podes correr a classe `TarefaServiceTest` diretamente no IDE (IntelliJ IDEA) ou via terminal com Maven:

```bash
mvn test