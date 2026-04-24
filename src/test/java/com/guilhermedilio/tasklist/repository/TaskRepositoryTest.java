package com.guilhermedilio.tasklist.repository;

import com.guilhermedilio.tasklist.entity.Task;
import com.guilhermedilio.tasklist.entity.enums.StatusTask;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import java.util.List;
import java.util.Optional;

@ExtendWith(SpringExtension.class)
@DataJpaTest
@ActiveProfiles(value = "test")
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
public class TaskRepositoryTest {

  @Autowired
  TaskRepository repository;

  @Autowired
  TestEntityManager entityManager;

  @Test
  public void devePersistirUmaTarefaNaBaseDeDados() {
    // cenário
    Task task = criarTask();

    // ação
    Task taskSalva = entityManager.persist(task);

    // verificação
    Assertions.assertThat(taskSalva.getId()).isNotNull();
    Assertions.assertThat(taskSalva.getStatus()).isEqualTo(StatusTask.PENDENTE);
  }

  @Test
  public void deveBuscarUmaTarefaPorId() {
    // cenário
    Task task = criarTask();
    entityManager.persist(task);

    // ação
    Optional<Task> result = repository.findById(task.getId());

    // verificação
    Assertions.assertThat(result.isPresent()).isTrue();
  }

  @Test
  public void deveListarTodasAsTarefas() {
    // cenário: salva duas tarefas
    entityManager.persist(criarTask());
    entityManager.persist(criarTask());

    // ação
    List<Task> result = repository.findAll();

    // verificação: a lista deve ter tamanho 2
    Assertions.assertThat(result).hasSize(2);
  }

  @Test
  public void deveDeletarUmaTarefa() {
    // cenário: salva uma tarefa
    Task task = criarTask();
    Task taskSalva = entityManager.persist(task);

    // ação: deleta a tarefa
    repository.delete(taskSalva);

    // verificação: tenta buscar e garante que não existe mais
    Optional<Task> result = repository.findById(taskSalva.getId());
    Assertions.assertThat(result.isPresent()).isFalse();
  }

  // Metodo auxiliar para gerar uma entidade base
  public static Task criarTask() {
    return Task.builder()
            .name("Estudar Spring")
            .description("Fazer testes de integração")
            .details("Usando o H2 Database")
            .status(StatusTask.PENDENTE)
            .build();
  }
}