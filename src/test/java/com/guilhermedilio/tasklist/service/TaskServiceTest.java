package com.guilhermedilio.tasklist.service;

import com.guilhermedilio.tasklist.dto.CreateTaskResponseDTO;
import com.guilhermedilio.tasklist.dto.DefaultTaskResponseDTO;
import com.guilhermedilio.tasklist.dto.TaskRequestDTO;
import com.guilhermedilio.tasklist.dto.UpdateTaskRequestDTO;
import com.guilhermedilio.tasklist.entity.Task;
import com.guilhermedilio.tasklist.entity.enums.StatusTask;
import com.guilhermedilio.tasklist.exceptions.TaskNotFoundException;
import com.guilhermedilio.tasklist.repository.TaskRepository;
import com.guilhermedilio.tasklist.service.imp.TaskServiceImp;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import java.util.List;
import java.util.Optional;

@ExtendWith(SpringExtension.class)
@SpringBootTest
@ActiveProfiles("test")
public class TaskServiceTest {

  @Autowired
  TaskServiceImp service;

  @Autowired
  TaskRepository repository;

  @Test
  public void deveCriarUmaTarefaComSucesso() {
    repository.deleteAll();
    TaskRequestDTO dto = new TaskRequestDTO("Nova Tarefa", "Desc", "Detalhes");

    CreateTaskResponseDTO resultado = service.create(dto);

    Assertions.assertNotNull(resultado.id());
    Assertions.assertEquals("Nova Tarefa", resultado.name());
    Assertions.assertEquals(StatusTask.PENDENTE, resultado.status());
  }

  @Test
  public void deveBuscarTarefaPorIdComSucesso() {
    repository.deleteAll();
    Task task = criarTaskBase();
    Task savedTask = repository.save(task);

    DefaultTaskResponseDTO resultado = service.findTaskById(savedTask.getId());

    Assertions.assertEquals(savedTask.getId(), resultado.id());
    Assertions.assertEquals("Tarefa Teste", resultado.name());
  }

  @Test
  public void deveLancarErroAoBuscarTarefaPorIdInexistente() {
    repository.deleteAll();
    Long idInexistente = 99L;

    Assertions.assertThrows(TaskNotFoundException.class, () -> {
      service.findTaskById(idInexistente);
    });
  }

  @Test
  public void deveCompletarUmaTarefaMudandoStatus() {
    repository.deleteAll();
    Task task = criarTaskBase();
    Task savedTask = repository.save(task);

    DefaultTaskResponseDTO resultado = service.completeTask(savedTask.getId());

    Assertions.assertEquals(StatusTask.CONCLUIDA, resultado.status());
  }

  @Test
  public void deveListarTodasAsTarefas() {
    repository.deleteAll();
    repository.save(criarTaskBase());
    repository.save(criarTaskBase());

    List<DefaultTaskResponseDTO> resultado = service.list();

    Assertions.assertEquals(2, resultado.size());
  }

  @Test
  public void deveAtualizarUmaTarefaParcialmente() {
    repository.deleteAll();
    Task task = criarTaskBase();
    Task savedTask = repository.save(task);

    // Simula o usuário mandando apenas um novo NOME. Descrição e Detalhes vêm nulos.
    UpdateTaskRequestDTO dto = new UpdateTaskRequestDTO("Nome Atualizado", null, null);

    DefaultTaskResponseDTO resultado = service.updateTask(savedTask.getId(), dto);

    // Verifica se o nome mudou
    Assertions.assertEquals("Nome Atualizado", resultado.name());
    // Verifica se a descrição original foi mantida intacta
    Assertions.assertEquals("Desc Teste", resultado.description());
  }

  @Test
  public void deveDeletarUmaTarefaComSucesso() {
    repository.deleteAll();
    Task task = criarTaskBase();
    Task savedTask = repository.save(task);

    service.deleteTask(savedTask.getId());

    // Vai direto no repositório ver se a tarefa ainda existe no H2
    Optional<Task> taskDeletada = repository.findById(savedTask.getId());
    Assertions.assertTrue(taskDeletada.isEmpty());
  }

  // Metodo auxiliar para criar uma tarefa padrão e limpar o código dos testes
  private Task criarTaskBase() {
    return Task.builder()
            .name("Tarefa Teste")
            .description("Desc Teste")
            .details("Detalhes Teste")
            .status(StatusTask.PENDENTE)
            .build();
  }
}