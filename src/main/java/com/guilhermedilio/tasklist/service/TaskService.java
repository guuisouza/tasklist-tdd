package com.guilhermedilio.tasklist.service;

import com.guilhermedilio.tasklist.dto.CreateTaskResponseDTO;
import com.guilhermedilio.tasklist.dto.DefaultTaskResponseDTO;
import com.guilhermedilio.tasklist.dto.TaskRequestDTO;
import com.guilhermedilio.tasklist.dto.UpdateTaskRequestDTO;

import java.util.List;

public interface TaskService {
  CreateTaskResponseDTO create(TaskRequestDTO data);

  List<DefaultTaskResponseDTO> list();

  DefaultTaskResponseDTO findTaskById(Long id);

  DefaultTaskResponseDTO updateTask(Long id, UpdateTaskRequestDTO data);

  DefaultTaskResponseDTO completeTask(Long id);

  void deleteTask(Long id);
}
