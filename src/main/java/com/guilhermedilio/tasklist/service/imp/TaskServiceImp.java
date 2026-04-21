package com.guilhermedilio.tasklist.service.imp;

import com.guilhermedilio.tasklist.dto.CreateTaskResponseDTO;
import com.guilhermedilio.tasklist.dto.DefaultTaskResponseDTO;
import com.guilhermedilio.tasklist.dto.TaskRequestDTO;
import com.guilhermedilio.tasklist.dto.UpdateTaskRequestDTO;
import com.guilhermedilio.tasklist.entity.Task;
import com.guilhermedilio.tasklist.entity.enums.StatusTask;
import com.guilhermedilio.tasklist.exceptions.TaskNotFoundException;
import com.guilhermedilio.tasklist.repository.TaskRepository;
import com.guilhermedilio.tasklist.service.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskServiceImp implements TaskService {
  private final TaskRepository repository;

  @Override
  public CreateTaskResponseDTO create(TaskRequestDTO data) {
    Task newTask = Task.builder().name(data.name()).description(data.description()).details(data.details()).status(StatusTask.PENDENTE).build();

    Task savedTask = repository.save(newTask);

    return convertTaskResponseDTO(savedTask);
  }

  @Override
  public List<DefaultTaskResponseDTO> list() {
    return repository.findAll().stream().map(this::convertDefaultTaskResponseDTO).toList();
  }

  @Override
  public DefaultTaskResponseDTO findTaskById(Long id) {
    Task task = repository.findById(id).orElseThrow(() -> new TaskNotFoundException("Tarefa com ID " + id + " não encontrada"));

    return convertDefaultTaskResponseDTO(task);
  }

  @Override
  public DefaultTaskResponseDTO updateTask(Long id, UpdateTaskRequestDTO data) {
    Task taskFound = repository.findById(id)
            .orElseThrow(() -> new TaskNotFoundException("Tarefa com ID " + id + " não encontrada"));

    if (data.name() != null) {
      taskFound.setName(data.name());
    }

    if (data.description() != null) {
      taskFound.setDescription(data.description());
    }

    if (data.details() != null) {
      taskFound.setDetails(data.details());
    }

    Task updatedTask = repository.save(taskFound);
    return convertDefaultTaskResponseDTO(updatedTask);
  }

  @Override
  public void deleteTask(Long id) {
    Task taskFound = repository.findById(id)
            .orElseThrow(() -> new TaskNotFoundException("Tarefa com ID " + id + " não encontrada"));

    repository.delete(taskFound);
  }

  @Override
  public DefaultTaskResponseDTO completeTask(Long id) {
    Task taskFound = repository.findById(id)
            .orElseThrow(() -> new TaskNotFoundException("Tarefa com ID " + id + " não encontrada"));

    taskFound.setStatus(StatusTask.CONCLUIDA);

    Task completedTask = repository.save(taskFound);
    return convertDefaultTaskResponseDTO(completedTask);
  }


  private CreateTaskResponseDTO convertTaskResponseDTO(Task task) {
    return new CreateTaskResponseDTO(
            task.getId(),
            task.getName(),
            task.getDescription(),
            task.getStatus(),
            task.getDetails(),
            task.getCreatedAt()
    );
  }

  private DefaultTaskResponseDTO convertDefaultTaskResponseDTO(Task task) {
    return new DefaultTaskResponseDTO(
            task.getId(),
            task.getName(),
            task.getDescription(),
            task.getStatus(),
            task.getDetails(),
            task.getCreatedAt(),
            task.getUpdatedAt()
    );
  }
}
